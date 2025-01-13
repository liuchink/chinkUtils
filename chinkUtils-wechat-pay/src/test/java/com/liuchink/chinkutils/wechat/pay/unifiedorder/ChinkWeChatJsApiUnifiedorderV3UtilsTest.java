package com.liuchink.chinkutils.wechat.pay.unifiedorder;

import java.io.IOException;

import org.junit.Test;

import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.jsapi.JsapiServiceExtension;
import com.wechat.pay.java.service.payments.jsapi.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;

import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/2 14:19
 */
@Slf4j
public class ChinkWeChatJsApiUnifiedorderV3UtilsTest {

    @Test
    public void unifiedorder() {
        Config config =
            new RSAAutoCertificateConfig.Builder().merchantId("1409779902").privateKeyFromPath("c://apiclient_key.pem")
                .merchantSerialNumber("2FAD41A0A5EA472F6E9A2DF510DA7F4BAA23DD53")
                .apiV3Key("my888888888888888888888888888888").build();
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        PrepayRequest request = new PrepayRequest();
        request.setAppid("wxee63086ac09175f2");
        request.setMchid("14097799021");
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
        try {
            service.prepayWithRequestPayment(request);
            final PrepayWithRequestPaymentResponse prepayWithRequestPaymentResponse =
                service.prepayWithRequestPayment(request);
            log.info("{}", prepayWithRequestPaymentResponse);
        } catch (ServiceException exception) {
            log.error(exception.getResponseBody());
        }

    }

    @Test
    public void queryOrder() throws IOException {
        Config config =
            new RSAAutoCertificateConfig.Builder().merchantId("1703918086").privateKeyFromPath("c://apiclient_key.pem")
                .merchantSerialNumber("7EED161E0933E50457BD43DEF2A49CCE07AFCD7F")
                .apiV3Key("PuJiHuaTang202588888888888888888").build();
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        QueryOrderByOutTradeNoRequest queryRequest = new QueryOrderByOutTradeNoRequest();
        queryRequest.setMchid("1703918086");
        queryRequest.setOutTradeNo("4200002556202501060677985103");

        try {
            Transaction result = service.queryOrderByOutTradeNo(queryRequest);
            System.out.println(result.getTradeState());
        } catch (ServiceException e) {
            // API返回失败, 例如ORDER_NOT_EXISTS
            System.out.printf("code=[%s], message=[%s]\n", e.getErrorCode(), e.getErrorMessage());
            System.out.printf("reponse body=[%s]\n", e.getResponseBody());
        }
    }
}