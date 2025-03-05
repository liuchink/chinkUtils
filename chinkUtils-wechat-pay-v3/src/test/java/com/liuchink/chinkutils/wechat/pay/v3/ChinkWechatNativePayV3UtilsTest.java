package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.payments.nativepay.model.Amount;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayRequest;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse;

import cn.hutool.core.util.IdUtil;

/**
 * @author liugang
 * @since 2025/3/5 14:02
 */
@Slf4j
public class ChinkWechatNativePayV3UtilsTest {
    String appId = "wxee63086ac09175f2";
    String merchantId = "1409779902";
    String keyPath = "c://apiclient_key.pem";
    String merchantSerialNumber = "2FAD41A0A5EA472F6E9A2DF510DA7F4BAA23DD53";
    String apiV3Key = "my888888888888888888888888888888";
    Config config = new RSAAutoCertificateConfig.Builder().merchantId(merchantId).privateKeyFromPath(keyPath)
        .merchantSerialNumber(merchantSerialNumber).apiV3Key(apiV3Key).build();

    @Test
    public void prepay() {
        ChinkWechatNativePayV3Utils chinkWechatNativePayV3Utils = new ChinkWechatNativePayV3Utils();
        PrepayRequest prepayRequest = new PrepayRequest();
        prepayRequest.setAppid(appId);
        prepayRequest.setMchid(merchantId);
        prepayRequest.setDescription("description");
        prepayRequest.setOutTradeNo(IdUtil.simpleUUID());
        prepayRequest.setNotifyUrl("https://www.123.com");
        Amount amount = new Amount();
        amount.setCurrency("CNY");
        amount.setTotal(1);
        prepayRequest.setAmount(amount);
        final WechatPayV3Resp<PrepayResponse> prepay = chinkWechatNativePayV3Utils.prepay(config, prepayRequest);
        log.info("prepay:{}", ChinkFastJson2Utils.toJsonString(prepay));

    }
}