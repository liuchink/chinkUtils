package com.liuchink.chinkutils.alipay;

import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeFastpayRefundQueryModel;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.*;
import com.alipay.api.response.*;
import com.liuchink.chinkutils.alipay.bean.AlipayConfigReq;

import cn.hutool.core.text.CharSequenceUtil;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAlipayAppUtils {

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeAppPayModel alipayTradeAppPayModel
     *
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:39
     */
    public AlipayTradeAppPayResponse alipayTradeAppPay(AlipayConfigReq alipayConfigReq,
        AlipayTradeAppPayModel alipayTradeAppPayModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
        request.setBizModel(alipayTradeAppPayModel);
        AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
        log.debug("alipayTradeAppPay：responseBody：{}", ChinkFastJson2Utils.toJsonString(response));
        return response;
    }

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
    public AlipayTradeRefundResponse alipayTradeRefund(AlipayConfigReq alipayConfigReq,
        AlipayTradeRefundModel alipayTradeRefundModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
        request.setBizModel(alipayTradeRefundModel);
        AlipayTradeRefundResponse response = alipayClient.execute(request);
        log.debug("alipayTradeRefund：responseBody：{}", ChinkFastJson2Utils.toJsonString(response));
        return response;
    }

    /**
     *
     * 订单关闭
     *
     * @param alipayConfigReq alipayConfigReq
     * @param tradeNo tradeNo
     * @param outTradeNo outTradeNo
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:51
     */
    public AlipayTradeCloseResponse alipayTradeClose(AlipayConfigReq alipayConfigReq, String tradeNo, String outTradeNo)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeCloseRequest request = new AlipayTradeCloseRequest();
        JSONObject bizContent = new JSONObject();
        if (CharSequenceUtil.isNotBlank(tradeNo)) {
            bizContent.put("trade_no", tradeNo);
        }
        if (CharSequenceUtil.isNotBlank(outTradeNo)) {
            bizContent.put("out_trade_no", outTradeNo);
        }
        request.setBizContent(bizContent.toString());
        AlipayTradeCloseResponse response = alipayClient.execute(request);
        log.debug("alipayTradeClose：responseBody：{}", ChinkFastJson2Utils.toJsonString(response));
        return response;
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
    public AlipayTradeFastpayRefundQueryResponse alipayTradeFastpayRefundQuery(AlipayConfigReq alipayConfigReq,
        AlipayTradeFastpayRefundQueryModel alipayTradeFastpayRefundQueryModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeFastpayRefundQueryRequest request = new AlipayTradeFastpayRefundQueryRequest();
        request.setBizModel(alipayTradeFastpayRefundQueryModel);
        AlipayTradeFastpayRefundQueryResponse response = alipayClient.execute(request);
        log.debug("alipayTradeFastpayRefundQuery：responseBody：{}", ChinkFastJson2Utils.toJsonString(response));
        return response;
    }

    /**
     *
     * 支付查询
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeQueryModel alipayTradeQueryModel
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:55
     */
    public AlipayTradeQueryResponse alipayTradeQuery(AlipayConfigReq alipayConfigReq,
        AlipayTradeQueryModel alipayTradeQueryModel) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        request.setBizModel(alipayTradeQueryModel);
        AlipayTradeQueryResponse response = alipayClient.execute(request);
        log.debug("alipayTradeQuery：responseBody：{}", ChinkFastJson2Utils.toJsonString(response));
        return response;
    }

    private AlipayConfig getAlipayConfig(AlipayConfigReq alipayConfigReq) {
        AlipayConfig alipayConfig = new AlipayConfig();
        alipayConfig.setServerUrl("https://openapi.alipay.com/gateway.do");
        alipayConfig.setAppId(alipayConfigReq.getPayAppId());
        alipayConfig.setPrivateKey(alipayConfigReq.getAppPrivateKey());
        alipayConfig.setFormat("json");
        alipayConfig.setAlipayPublicKey(alipayConfigReq.getAppPublicKey());
        alipayConfig.setCharset("UTF-8");
        alipayConfig.setSignType("RSA2");
        return alipayConfig;
    }
}
