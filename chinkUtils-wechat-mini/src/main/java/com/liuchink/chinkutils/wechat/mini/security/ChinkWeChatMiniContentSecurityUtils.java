package com.liuchink.chinkutils.wechat.mini.security;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.IdUtil;
import okhttp3.*;

/**
 * 小程序内容安全检查
 *
 * @author liugang
 * @since 2019/9/11 9:56
 */
public class ChinkWeChatMiniContentSecurityUtils {
    private static final int TIMEOUT = 30000;
    private static final OkHttpClient OK_HTTP_CLIENT = new OkHttpClient();

    /**
     * 图片检查
     *
     * @param accessToken accessToken
     * @param inputStream inputStream
     * @throws IOException IOException
     * @return com.liuchink.hcutils.wechat.mini.common.bean.ErrorInfo
     * @author liugang
     * @since 2020/10/27 16:08 2019/9/11 11:41
     */
    public static ErrorInfo imgSecCheck(String accessToken, InputStream inputStream) throws IOException {
        String url = "https://api.weixin.qq.com/wxa/img_sec_check?access_token=" + accessToken;
        String result = upload(url, inputStream);
        inputStream.close();
        return JSON.parseObject(result, ErrorInfo.class);
    }

    /**
     * 图片检查
     *
     * @param file file
     * @param accessToken accessToken
     * @throws IOException IOException
     * @return com.liuchink.hcutils.wechat.mini.common.bean.ErrorInfo
     * @author liugang
     * @since 2020/10/27 16:08 2019/9/11 11:42
     */
    public static ErrorInfo imgSecCheck(String accessToken, File file) throws IOException {
        InputStream inputStream = Files.newInputStream(file.toPath());
        ErrorInfo errorInfo = imgSecCheck(accessToken, inputStream);
        inputStream.close();
        return errorInfo;
    }

    /**
     * 文字检查
     *
     * @param accessToken accessToken
     * @param content content
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.hcutils.wechat.mini.common.bean.ErrorInfo
     * @author liugang
     * @since 2020/10/27 16:08 2019/9/11 13:16
     */
    public static ErrorInfo msgSecCheck(String accessToken, String content)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String url = "https://api.weixin.qq.com/wxa/msg_sec_check?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("content", content);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPost(url, ChinkFastJson2Utils.toJsonStringByNoNull(map), false);
        return JSON.parseObject(httpResponse.getResult().getBody(), ErrorInfo.class);
    }

    /**
     * 上传文件
     *
     * @param url url
     * @param inputStream inputStream
     * @return java.lang.String
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static String upload(String url, InputStream inputStream) {
        RequestBody fileBody =
            RequestBody.create(MediaType.parse("application/octet-stream"), IoUtil.readBytes(inputStream));
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("media",
            IdUtil.fastSimpleUUID(), fileBody);
        RequestBody requestBody = builder.build();
        Request request = new Request.Builder().url(url).post(requestBody).build();
        return exec(request);
    }

    /**
     * 请求
     *
     * @param request request
     * @return java.lang.String
     * @author liugang
     * @since 2020/10/27 16:08
     */
    private static String exec(Request request) {
        OkHttpClient httpClient = OK_HTTP_CLIENT.newBuilder().connectTimeout(TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT, TimeUnit.SECONDS).readTimeout(TIMEOUT, TimeUnit.SECONDS).build();
        try {
            Response response = httpClient.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new RuntimeException("请求错误：" + response);
            }
            return Objects.requireNonNull(response.body()).string();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
