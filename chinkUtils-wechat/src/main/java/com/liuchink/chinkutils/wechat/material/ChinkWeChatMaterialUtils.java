package com.liuchink.chinkutils.wechat.material;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkHttpMediaType;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatErrorCodeUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.material.bean.WeChatMaterialArticle;
import com.liuchink.chinkutils.wechat.material.bean.WeChatMaterialList;
import com.liuchink.chinkutils.wechat.material.bean.WeChatMaterialType;
import com.liuchink.chinkutils.wechat.material.bean.WeChatUpdateMaterialMpNews;
import com.liuchink.chinkutils.wechat.material.result.*;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;

import java.io.*;
import java.nio.file.Files;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * 微信素材
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019/4/25 16:27
 */
@Slf4j
public class ChinkWeChatMaterialUtils {
    private static final int TIMEOUT = 30000;
    private static final OkHttpClient OK_HTTP_CLIENT = new OkHttpClient();

    private ChinkWeChatMaterialUtils() {}

    // -------------------临时素材----------------------------//
    /**
     * 上传临时素材文件，有效期3天
     *
     * @param accessToken accessToken
     * @param weChatMaterialType weChatMaterialType
     * @param file file
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatMaterialTempResp uploadMaterialTemp(String accessToken, WeChatMaterialType weChatMaterialType,
        File file) throws InstantiationException, IllegalAccessException, IOException {
        String url = "https://api.weixin.qq.com/cgi-bin/media/upload?access_token=" + accessToken + "&type="
            + weChatMaterialType;
        log.debug("chinkUtils-wechat-material-uploadMaterialTemp-req：{}", url);
        String result = upload(url, file, null);
        log.debug("chinkUtils-wechat-material-resp：{}", result);
        return ChinkWeChatSendRequestUtils.parseResult(WeChatMaterialTempResp.class, result);
    }

    /**
     * 上传临时素材-图文正文、卡券logo
     *
     * @param accessToken accessToken
     * @param file file
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialUrlResp uploadImageForUrl(String accessToken, File file)
        throws InstantiationException, IllegalAccessException, IOException {
        String url = "https://api.weixin.qq.com/cgi-bin/media/uploadimg?access_token=" + accessToken;
        String result = upload(url, file, null);
        return ChinkWeChatSendRequestUtils.parseResult(WeChatMaterialUrlResp.class, result);
    }

    /**
     * 上传用于群发的图文素材
     *
     * @param accessToken accessToken
     * @param listArticle listArticle
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.material.result.WeChatMaterialResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialTempResp uploadMaterialMpNewsForSendMsg(String accessToken,
        List<WeChatMaterialArticle> listArticle) throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        Map<String, List<WeChatMaterialArticle>> articlesMap = Maps.newHashMap();
        String url = "https://api.weixin.qq.com/cgi-bin/media/uploadnews?access_token=" + accessToken;
        articlesMap.put("articles", listArticle);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(articlesMap);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMaterialTempResp.class, url, postValue,
            "chinkUtils-wechat-material-uploadMaterialMpNewsForSendMsg");
    }

    /**
     * 下载临时素材 <br>
     * 1、临时素材不包含图文素材<br>
     * 2、视频素材返回的是视频下载地址<br>
     *
     * @param accessToken accessToken
     * @param mediaId mediaId
     * @throws FileNotFoundException FileNotFoundException
     * @return com.liuchink.chinkutils.wechat.material.result.WeChatMaterialMediaFile
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialMediaFile downloadMaterialTemp(String accessToken, String mediaId,
        WeChatMaterialType weChatMaterialType, boolean isWrite, File file) throws IOException {
        WeChatMaterialMediaFile weChatMaterialMediaFile = new WeChatMaterialMediaFile();
        if ("mpnews".equals(weChatMaterialType.name())) {
            ErrorInfo errorInfo = new ErrorInfo();
            errorInfo.setErrCode("-1");
            errorInfo.setErrMsg("临时素材不包含图文素材");
            weChatMaterialMediaFile.setErrorInfo(errorInfo);
        } else {
            String url =
                "https://api.weixin.qq.com/cgi-bin/media/get?access_token=" + accessToken + "&media_id=" + mediaId;
            weChatMaterialMediaFile = download(url, weChatMaterialType, "");
            if (WeChatConstant.SUCCESS_STRING_0.equals(weChatMaterialMediaFile.getErrorInfo().getErrCode()) && isWrite
                && !"video".equals(weChatMaterialType.name())) {
                OutputStream outputStream = Files.newOutputStream(file.toPath());
                IoUtil.copy(weChatMaterialMediaFile.getFileStream(), outputStream);
                IoUtil.close(outputStream);
                IoUtil.close(weChatMaterialMediaFile.getFileStream());
            }

        }

        return weChatMaterialMediaFile;
    }

    // -------------------永久素材----------------------------//
    /**
     * 上传永久素材-仅支持图片，语音，缩略图，视频
     *
     * @param accessToken accessToken
     * @param file file
     * @param weChatMaterialType weChatMaterialType
     * @param title title
     * @param introduction introduction
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatMaterialResp uploadMaterialOther(String accessToken, WeChatMaterialType weChatMaterialType,
        File file, String title, String introduction)
        throws InstantiationException, IllegalAccessException, IOException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/add_material?access_token=" + accessToken + "&type="
            + weChatMaterialType;
        String result;
        if (StringUtils.containsAny(weChatMaterialType.name(), "image", "voice", "thumb")) {
            log.debug("chinkUtils-wechat-material-uploadMaterialOther-req：{}", url);
            result = upload(url, file, null);
            log.debug("chinkUtils-wechat-material-uploadMaterialOther-resp：{}", result);
        } else {
            Map<String, String> dataMap = Maps.newHashMap();
            dataMap.put("title", title);
            dataMap.put("introduction", introduction);
            String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(dataMap);
            log.debug("chinkUtils-wechat-material-uploadMaterialOther-req：{}", url + "&" + postValue);
            result = upload(url, file, postValue);
            log.debug("chinkUtils-wechat-material-uploadMaterialOther-resp：{}", result);

        }
        return ChinkWeChatSendRequestUtils.parseResult(WeChatMaterialResp.class, result);
    }

    /**
     * 上传永久素材-仅支持图片，语音，缩略图
     *
     * @param accessToken accessToken
     * @param file file
     * @param weChatMaterialType weChatMaterialType
     * @throws IllegalAccessException IllegalAccessException
     * @throws InstantiationException InstantiationException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatMaterialResp uploadMaterialOther(String accessToken, WeChatMaterialType weChatMaterialType,
        File file) throws IllegalAccessException, InstantiationException, IOException {
        return uploadMaterialOther(accessToken, weChatMaterialType, file, null, null);
    }

    /**
     * 上传永久素材-图文
     *
     * @param accessToken accessToken
     * @param listArticle listArticle
     * @return java.lang.String
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialResp uploadMaterialMpNews(String accessToken, List<WeChatMaterialArticle> listArticle)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        Map<String, List<WeChatMaterialArticle>> articlesMap = Maps.newHashMap();
        String url = "https://api.weixin.qq.com/cgi-bin/material/add_news?access_token=" + accessToken;
        articlesMap.put("articles", listArticle);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(articlesMap);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMaterialResp.class, url, postValue,
            "chinkUtils-wechat-material-uploadMaterialMpNews");
    }

    /**
     * 下载永久素材<br>
     * 1、图文返回的是JSON结构信息<br>
     * 2、视频素材返回的是视频下载地址<br>
     *
     * @param accessToken accessToken
     * @param mediaId mediaId
     * @throws IOException IOException
     * @return com.liuchink.chinkutils.wechat.material.result.WeChatMaterialMediaFile
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialMediaFile downloadMaterial(String accessToken, String mediaId,
        WeChatMaterialType weChatMaterialType, boolean isWrite, File file) throws IOException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/get_material?access_token=" + accessToken;
        Map<String, String> dataMap = Maps.newHashMap();
        dataMap.put("media_id", mediaId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(dataMap);
        WeChatMaterialMediaFile weChatMaterialMediaFile = download(url, weChatMaterialType, postValue);
        if (WeChatConstant.SUCCESS_STRING_0.equals(weChatMaterialMediaFile.getErrorInfo().getErrCode()) && isWrite
            && !"video".equals(weChatMaterialType.name()) && !"mpnews".equals(weChatMaterialType.name())) {
            OutputStream outputStream = Files.newOutputStream(file.toPath());
            IoUtil.copy(weChatMaterialMediaFile.getFileStream(), outputStream);
            IoUtil.close(outputStream);
            IoUtil.close(weChatMaterialMediaFile.getFileStream());
        }

        return weChatMaterialMediaFile;
    }

    /**
     * 删除永久素材
     *
     * @param accessToken accessToken
     * @param mediaId mediaId
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.material.bean.WeChatMaterialResult
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static ErrorInfo deleteMaterial(String accessToken, String mediaId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/del_material?access_token=" + accessToken;
        Map<String, String> dataMap = Maps.newHashMap();
        dataMap.put("media_id", mediaId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(dataMap);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-material-deleteMaterial")
            .getErrorInfo();
    }

    /**
     * 获取素材总数
     *
     * @param accessToken accessToken
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.material.result.WeChatMaterialResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialCountResp getMaterialCount(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/get_materialcount?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMaterialCountResp.class, url,
            "chinkUtils-wechat-material-getMaterialCount");
    }

    /**
     * 获取素材列表
     *
     * @param accessToken accessToken
     * @param weChatMaterialList weChatMaterialList
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMaterialListResp getMaterialList(String accessToken, WeChatMaterialList weChatMaterialList)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/batchget_material?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatMaterialList);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMaterialListResp.class, url, postValue,
            "chinkUtils-wechat-material-getMaterialList");
    }

    /**
     * 修改永久图文素材
     *
     * @param accessToken accessToken
     * @param weChatUpdateMaterialMpNews weChatUpdateMaterialMpNews
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static ErrorInfo updateMaterialMpNews(String accessToken,
        WeChatUpdateMaterialMpNews weChatUpdateMaterialMpNews) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/material/update_news?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatUpdateMaterialMpNews);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-material-updateMaterialMpNews")
            .getErrorInfo();
    }

    // -------------------公用私有方法----------------------------//
    /**
     * 下载素材
     *
     * @param url url
     * @return com.liuchink.chinkutils.wechat.material.result.WeChatMaterialMediaFile
     * @author liugang
     * @since 2020/12/28 9:43
     */
    private static WeChatMaterialMediaFile download(String url, WeChatMaterialType weChatMaterialType, String params)
        throws IOException {
        OkHttpClient httpClient = OK_HTTP_CLIENT.newBuilder().connectTimeout(TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT, TimeUnit.SECONDS).readTimeout(TIMEOUT, TimeUnit.SECONDS).build();
        Request request;
        if (StringUtils.isNotBlank(params)) {
            RequestBody body = RequestBody.create(params, ChinkHttpMediaType.APPLICATION_X_WWW_FORM_URLENCODED);
            request = new Request.Builder().url(url).post(body).build();
        } else {
            request = new Request.Builder().url(url).get().build();
        }
        WeChatMaterialMediaFile weChatMaterialMediaFile = new WeChatMaterialMediaFile();
        ErrorInfo errorInfo = new ErrorInfo();
        try (Response response = httpClient.newCall(request).execute();) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("请求错误： " + response);
            }
            ResponseBody body = response.body();
            if (body == null) {
                errorInfo.setErrCode("-1");
                errorInfo.setErrMsg("返回内容为空");
                weChatMaterialMediaFile.setErrorInfo(errorInfo);
                return weChatMaterialMediaFile;
            }
            MediaType mediaType = body.contentType();
            // 图文或视频下载
            if ("video".equals(weChatMaterialType.name()) || "mpnews".equals(weChatMaterialType.name())) {
                String bodyStr = body.string();
                errorInfo = JSON.parseObject(bodyStr, ErrorInfo.class);
                if (WeChatConstant.SUCCESS_STRING_0.equals(errorInfo.getErrCode())) {
                    weChatMaterialMediaFile = JSON.parseObject(bodyStr, WeChatMaterialMediaFile.class);
                } else {
                    errorInfo.setErrMsg(CharSequenceUtil.blankToDefault(
                        ChinkWeChatErrorCodeUtils.ERROR_MAP.get(errorInfo.getErrCode()), errorInfo.getErrMsg()));
                }
            } else {
                BufferedInputStream bis = new BufferedInputStream(body.byteStream());
                String ds = response.header("Content-disposition");
                if (StringUtils.isNotBlank(ds)) {
                    String fullName =
                        Objects.requireNonNull(ds).substring(ds.indexOf("filename=\"") + 10, ds.length() - 1);
                    String relName = fullName.substring(0, fullName.lastIndexOf("."));
                    String suffix = fullName.substring(relName.length() + 1);
                    weChatMaterialMediaFile.setFullName(fullName);
                    weChatMaterialMediaFile.setFileName(relName);
                    weChatMaterialMediaFile.setSuffix(suffix);
                }
                weChatMaterialMediaFile.setContentLength(body.contentLength() + "");
                if (mediaType != null) {
                    weChatMaterialMediaFile.setContentType(mediaType.type());
                }
                weChatMaterialMediaFile.setFileStream(bis);
            }
            weChatMaterialMediaFile.setErrorInfo(errorInfo);
        } catch (IOException exception) {
            throw new IOException(exception);
        }
        return weChatMaterialMediaFile;
    }

    /**
     * 上传文件
     *
     * @param url url
     * @param params params
     * @param file file
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    private static String upload(String url, File file, String params) throws IOException {
        RequestBody fileBody = RequestBody.create(file, MediaType.parse("application/octet-stream"));
        MultipartBody.Builder builder =
            new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("media", file.getName(), fileBody);
        if (StringUtils.isNotBlank(params)) {
            builder.addFormDataPart("description", params);
        }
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
     * @since 2020/12/28 9:43
     */
    private static String exec(Request request) throws IOException {
        OkHttpClient httpClient = OK_HTTP_CLIENT.newBuilder().connectTimeout(TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT, TimeUnit.SECONDS).readTimeout(TIMEOUT, TimeUnit.SECONDS).build();
        try (Response response = httpClient.newCall(request).execute();) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("请求错误：" + response);
            }
            return Objects.requireNonNull(response.body()).string();
        } catch (IOException exception) {
            throw new IOException(exception);
        }
    }
}
