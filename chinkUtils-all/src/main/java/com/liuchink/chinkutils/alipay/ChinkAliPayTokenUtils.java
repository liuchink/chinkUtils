package com.liuchink.chinkutils.alipay;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipaySystemOauthTokenRequest;
import com.alipay.api.response.AlipaySystemOauthTokenResponse;

import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Deprecated
@Slf4j
public class ChinkAliPayTokenUtils {

    private ChinkAliPayTokenUtils() {

    }

    /**
     *
     * 换取授权访问令牌
     *
     * @param alipayConfigReq alipayConfigReq
     * @param code code
     *
     * @return com.alipay.api.response.AlipaySystemOauthTokenResponse
     * @author liuchink
     * @since 2022/5/31 10:18
     */
    @Deprecated
    public static AlipaySystemOauthTokenResponse getOauthToken(AliPayConfigReq alipayConfigReq, String code)
        throws AlipayApiException {
        AlipayClient alipayClient =
            new DefaultAlipayClient("https://openapi.alipay.com/gateway.do", alipayConfigReq.getPayAppId(),
                alipayConfigReq.getPayPrivateKey(), "json", "GBK", alipayConfigReq.getPayPublicKey(), "RSA2");
        AlipaySystemOauthTokenRequest alipaySystemOauthTokenRequest = new AlipaySystemOauthTokenRequest();
        alipaySystemOauthTokenRequest.setGrantType("authorization_code");
        alipaySystemOauthTokenRequest.setCode(code);
        return alipayClient.execute(alipaySystemOauthTokenRequest);
    }
}
