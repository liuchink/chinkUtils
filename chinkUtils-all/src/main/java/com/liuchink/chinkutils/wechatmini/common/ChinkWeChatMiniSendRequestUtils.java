package com.liuchink.chinkutils.wechatmini.common;

import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.net.ChinkOkHttpV3Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatErrorCodeUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 微信发送请求
 *
 * @author liuchink
 * @since 2020/10/27 16:08 2019/6/29 23:22
 */
@Slf4j
public class ChinkWeChatMiniSendRequestUtils {
    private static final ChinkOkHttpV3Utils CHINK_OKHTTP_V3_UTILS = new ChinkOkHttpV3Utils();

    private ChinkWeChatMiniSendRequestUtils() {

    }

    /**
     * 发送请求
     *
     * @param url url
     * @param postValue postValue
     * @param <T> resultClass
     * @param methodName methodName
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws IllegalAccessException IllegalAccessException
     * @throws InstantiationException InstantiationException
     * @return T
     * @author liuchink
     * @since 2020/10/27 16:08
     */
    public static <T extends WeChatCommonResp> T sendPostRequest(Class<T> resultClass, String url, String postValue,
        String methodName) throws Exception, InvocationTargetException, NoSuchMethodException {
        log.debug("{}->-req：{},{}", methodName, url, postValue);
        HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(url, postValue);
        log.debug("{}->-resp：{}，code：{}", methodName, httpResponse.getResult().getBody(),
            httpResponse.getStatus().getCode());
        return parseResult(resultClass, httpResponse.getResult().getBody());
    }

    /**
     * 发送请求
     *
     * @param url url
     * @param <T> resultClass
     * @param methodName methodName
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @throws IllegalAccessException IllegalAccessException
     * @throws InstantiationException InstantiationException
     * @return T
     * @author liuchink
     * @since 2020/10/27 16:08
     */
    public static <T extends WeChatCommonResp> T sendGetRequest(Class<T> resultClass, String url, String methodName)
        throws Exception, InvocationTargetException, NoSuchMethodException {
        log.debug("{}->-req：{}", methodName, url);
        HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(url);
        log.debug("{}->-resp：{},code：{}", methodName, httpResponse.getResult().getBody(),
            httpResponse.getStatus().getCode());
        return parseResult(resultClass, httpResponse.getResult().getBody());
    }

    /**
     * 结果解析
     *
     * @param <T> resultClass
     * @param resultStr resultStr
     * @throws IllegalAccessException IllegalAccessException
     * @throws InstantiationException InstantiationException
     * @return T
     * @author liuchink
     * @since 2020/10/27 16:08
     */
    public static <T extends WeChatCommonResp> T parseResult(Class<T> resultClass, String resultStr)
        throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        T result = resultClass.getConstructor().newInstance();
        ErrorInfo errorInfo = JSON.parseObject(resultStr, ErrorInfo.class);
        if (WeChatConstant.SUCCESS_STRING_0.equals(errorInfo.getErrCode())) {
            result = JSON.parseObject(resultStr, resultClass);
        } else {
            errorInfo.setErrMsg(CharSequenceUtil.blankToDefault(
                ChinkWeChatErrorCodeUtils.ERROR_MAP.get(errorInfo.getErrCode()), errorInfo.getErrMsg()));
        }
        result.setErrorInfo(errorInfo);
        return result;
    }
}
