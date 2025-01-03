package com.liuchink.chinkutils.wechat.pay.unifiedorder;

import java.io.IOException;

import org.junit.Test;

import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.payments.jsapi.JsapiServiceExtension;
import com.wechat.pay.java.service.payments.jsapi.model.Amount;
import com.wechat.pay.java.service.payments.jsapi.model.Payer;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayWithRequestPaymentResponse;

import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/2 14:19
 */
@Slf4j
public class ChinkWeChatJsApiUnifiedorderV3UtilsTest {

    @Test
    public void unifiedorder() throws IOException {
        Config config =
            new RSAAutoCertificateConfig.Builder().merchantId("1409779902").privateKeyFromPath("c://apiclient_key.pem")
                .merchantSerialNumber("2FAD41A0A5EA472F6E9A2DF510DA7F4BAA23DD53")
                .apiV3Key("my888888888888888888888888888888").build();
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        PrepayRequest request = new PrepayRequest();
        request.setAppid("wxee63086ac09175f2");
        request.setMchid("1409779902");
        request.setDescription("description");
        request.setOutTradeNo(IdUtil.simpleUUID());
        request.setNotifyUrl("https://www.123.com");
        Amount amount = new Amount();
        amount.setCurrency("CNY");
        amount.setTotal(100);
        request.setAmount(amount);
        Payer payer = new Payer();
        payer.setOpenid("oyLKt4vKHBi19iwPcXL_KLuENkHg");
        request.setPayer(payer);
        service.prepayWithRequestPayment(request);
        final PrepayWithRequestPaymentResponse prepayWithRequestPaymentResponse =
            service.prepayWithRequestPayment(request);
        log.info("{}", prepayWithRequestPaymentResponse);
    }
}