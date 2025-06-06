package com.liuchink.chinkutils.wechat.pay.v3;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.payments.jsapi.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;

import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/13 16:30
 */
@Slf4j
public class ChinkWechatPayMiniV3UtilsTest {
    String appId = "wxee63086ac09175f2";
    String merchantId = "1409779902";
    String keyPath = "c://apiclient_key.pem";
    String merchantSerialNumber = "2FAD41A0A5EA472F6E9A2DF510DA7F4BAA23DD53";
    String apiV3Key = "my888888888888888888888888888888";
    Config config = new RSAAutoCertificateConfig.Builder().merchantId(merchantId).privateKeyFromPath(keyPath)
        .merchantSerialNumber(merchantSerialNumber).apiV3Key(apiV3Key).build();

    @Test
    public void prepayWithRequestPayment() {
        ChinkWechatPayMiniV3Utils chinkWechatPayMiniV3Utils = new ChinkWechatPayMiniV3Utils();
        PrepayRequest prepayRequest = new PrepayRequest();
        prepayRequest.setAppid(appId);
        prepayRequest.setMchid(merchantId);
        prepayRequest.setDescription("description");
        prepayRequest.setOutTradeNo(IdUtil.simpleUUID());
        prepayRequest.setNotifyUrl("https://www.123.com");
        Amount amount = new Amount();
        amount.setCurrency("CNY");
        amount.setTotal(100);
        prepayRequest.setAmount(amount);
        Payer payer = new Payer();
        payer.setOpenid("oyLKt4vKHBi19iwPcXL_KLuENkHg");
        prepayRequest.setPayer(payer);
        final WechatPayV3Resp<PrepayWithRequestPaymentResponse> prepayWithRequestPaymentResponseWechatV3Resp =
            chinkWechatPayMiniV3Utils.prepayWithRequestPayment(config, prepayRequest);
        log.info("prepayWithRequestPaymentResponseWechatV3Resp:{}", prepayWithRequestPaymentResponseWechatV3Resp);
    }

    @Test
    public void queryOrderByOutTradeNo() {
        QueryOrderByOutTradeNoRequest queryRequest = new QueryOrderByOutTradeNoRequest();
        queryRequest.setMchid(merchantId);
        queryRequest.setOutTradeNo("382f6fb510ef454aabfc6d63eded4aa1");
        ChinkWechatPayMiniV3Utils chinkWechatPayMiniV3Utils = new ChinkWechatPayMiniV3Utils();
        final WechatPayV3Resp<Transaction> transactionWechatV3Resp;
        transactionWechatV3Resp = chinkWechatPayMiniV3Utils.queryOrderByOutTradeNo(config, queryRequest);
        log.info("transactionWechatV3Resp:{}", transactionWechatV3Resp);
    }

    @Test
    public void closeOrder() {
        CloseOrderRequest closeOrderRequest = new CloseOrderRequest();
        closeOrderRequest.setMchid(merchantId);
        closeOrderRequest.setOutTradeNo("4200002556202501060677985103");
        ChinkWechatPayMiniV3Utils chinkWechatPayMiniV3Utils = new ChinkWechatPayMiniV3Utils();
        chinkWechatPayMiniV3Utils.closeOrder(config, closeOrderRequest);
    }
}