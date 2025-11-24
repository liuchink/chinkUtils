package com.liuchink.chinkutils.alipay;

import com.alipay.api.AlipayConfig;
import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayBaseUtils {
    private ChinkAliPayBaseUtils() {

    }

    public static AlipayConfig getAlipayConfig(AliPayConfigReq aliPayConfigReq) {
        AlipayConfig alipayConfig = new AlipayConfig();
        alipayConfig.setServerUrl("https://openapi.alipay.com/gateway.do");
        alipayConfig.setAppId(aliPayConfigReq.getPayAppId());
        alipayConfig.setPrivateKey(aliPayConfigReq.getPayPrivateKey());
        alipayConfig.setFormat("json");
        alipayConfig.setAlipayPublicKey(aliPayConfigReq.getPayPublicKey());
        alipayConfig.setCharset("UTF-8");
        alipayConfig.setSignType("RSA2");
        return alipayConfig;
    }
}
