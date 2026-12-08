package com.liuchink.chinkutils.alipay;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.request.AlipaySystemOauthTokenRequest;
import com.alipay.api.response.AlipaySystemOauthTokenResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayTokenV2Utils {

    private ChinkAliPayTokenV2Utils() {

    }

    /**
     *
     * 换取授权访问令牌
     *
     * @param code code
     *
     * @return com.alipay.api.response.AlipaySystemOauthTokenResponse
     * @author liuchink
     * @since 2022/5/31 10:18
     */
    @Deprecated
    public static AlipaySystemOauthTokenResponse getOauthToken(AlipayClient alipayClient, String code)
        throws AlipayApiException {
        AlipaySystemOauthTokenRequest alipaySystemOauthTokenRequest = new AlipaySystemOauthTokenRequest();
        alipaySystemOauthTokenRequest.setGrantType("authorization_code");
        alipaySystemOauthTokenRequest.setCode(code);
        return alipayClient.execute(alipaySystemOauthTokenRequest);
    }
}
