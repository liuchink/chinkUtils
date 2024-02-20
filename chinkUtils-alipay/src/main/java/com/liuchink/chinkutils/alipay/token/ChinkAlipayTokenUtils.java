package com.liuchink.chinkutils.alipay.token;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipaySystemOauthTokenRequest;
import com.alipay.api.response.AlipaySystemOauthTokenResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAlipayTokenUtils {

    private ChinkAlipayTokenUtils() {

    }

    /**
     *
     * 换取授权访问令牌
     *
     * @param appId appId
     * @param code code
     * @param privateKey privateKey
     * @param publicKey publicKey
     *
     * @return com.alipay.api.response.AlipaySystemOauthTokenResponse
     * @author liugang
     * @since 2022/5/31 10:18
     */
    public static AlipaySystemOauthTokenResponse getOauthToken(String appId, String privateKey, String publicKey,
        String code) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do", appId, privateKey,
            "json", "GBK", publicKey, "RSA2");
        AlipaySystemOauthTokenRequest alipaySystemOauthTokenRequest = new AlipaySystemOauthTokenRequest();
        alipaySystemOauthTokenRequest.setGrantType("authorization_code");
        alipaySystemOauthTokenRequest.setCode(code);
        return alipayClient.execute(alipaySystemOauthTokenRequest);
    }
}
