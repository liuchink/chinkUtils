package com.liuchink.chinkutils.alipay;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeFastpayRefundQueryModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradeFastpayRefundQueryRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeFastpayRefundQueryResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayRefundUtils {

    /**
     *
     * 退款申请
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeRefundModel alipayTradeRefundModel
     *
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:51
     */
    public AlipayTradeRefundResponse alipayTradeRefund(AliPayConfigReq alipayConfigReq,
                                                       AlipayTradeRefundModel alipayTradeRefundModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeRefundRequest alipayTradeRefundRequest = new AlipayTradeRefundRequest();
        alipayTradeRefundRequest.setBizModel(alipayTradeRefundModel);
        log.debug("alipay-alipayTradeRefund-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeRefundModel));
        AlipayTradeRefundResponse alipayTradeRefundResponse = alipayClient.execute(alipayTradeRefundRequest);
        log.debug("alipay-alipayTradeWapPay-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeRefundResponse));
        return alipayTradeRefundResponse;
    }

    /**
     *
     * 退款查询
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeFastpayRefundQueryModel alipayTradeFastpayRefundQueryModel
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:52
     */
    public AlipayTradeFastpayRefundQueryResponse alipayTradeFastpayRefundQuery(AliPayConfigReq alipayConfigReq,
                                                                               AlipayTradeFastpayRefundQueryModel alipayTradeFastpayRefundQueryModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeFastpayRefundQueryRequest alipayTradeFastpayRefundQueryRequest =
            new AlipayTradeFastpayRefundQueryRequest();
        alipayTradeFastpayRefundQueryRequest.setBizModel(alipayTradeFastpayRefundQueryModel);
        log.debug("alipay-alipayTradeRefund-req:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeFastpayRefundQueryRequest));
        AlipayTradeFastpayRefundQueryResponse alipayTradeFastpayRefundQueryResponse =
            alipayClient.execute(alipayTradeFastpayRefundQueryRequest);
        log.debug("alipay-alipayTradeRefund-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeFastpayRefundQueryResponse));
        return alipayTradeFastpayRefundQueryResponse;
    }

    private AlipayConfig getAlipayConfig(AliPayConfigReq alipayConfigReq) {
        AlipayConfig alipayConfig = new AlipayConfig();
        alipayConfig.setServerUrl("https://openapi.alipay.com/gateway.do");
        alipayConfig.setAppId(alipayConfigReq.getPayAppId());
        alipayConfig.setPrivateKey(alipayConfigReq.getPayPrivateKey());
        alipayConfig.setFormat("json");
        alipayConfig.setAlipayPublicKey(alipayConfigReq.getPayPublicKey());
        alipayConfig.setCharset("UTF-8");
        alipayConfig.setSignType("RSA2");
        return alipayConfig;
    }
}
