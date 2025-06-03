package com.liuchink.chinkutils.alipay;

import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradePrecreateModel;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeCloseRequest;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeCloseResponse;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import com.liuchink.chinkutils.alipay.bean.AliPayTradeCloseReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayPrecreateUtils {

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradePrecreateModel alipayTradeAppPayModel
     *
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:39
     */
    public AlipayTradePrecreateResponse alipayTradePrecreate(AliPayConfigReq alipayConfigReq,
        AlipayTradePrecreateRequest alipayTradePrecreateRequest, AlipayTradePrecreateModel alipayTradePrecreateModel)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        alipayTradePrecreateRequest.setBizModel(alipayTradePrecreateModel);
        log.debug("alipay-precreate-alipayTradePrecreate-req:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradePrecreateModel));
        final AlipayTradePrecreateResponse alipayTradePrecreateResponse =
            alipayClient.execute(alipayTradePrecreateRequest);
        log.debug("alipay-precreate-alipayTradePrecreate-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradePrecreateResponse));
        return alipayTradePrecreateResponse;
    }

    /**
     *
     * 订单关闭
     *
     * @param alipayConfigReq alipayConfigReq
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:51
     */
    public AlipayTradeCloseResponse alipayTradeClose(AliPayConfigReq alipayConfigReq,
        AlipayTradeCloseRequest alipayTradeCloseRequest, AliPayTradeCloseReq alipayTradeCloseReq)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        JSONObject bizContent = new JSONObject();
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getTradeNo())) {
            bizContent.put("trade_no", alipayTradeCloseReq.getTradeNo());
        }
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getOutTradeNo())) {
            bizContent.put("out_trade_no", alipayTradeCloseReq.getOutTradeNo());
        }
        alipayTradeCloseRequest.setBizContent(bizContent.toString());
        log.debug("alipay-precreate-alipayTradeClose-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseReq));
        AlipayTradeCloseResponse alipayTradeCloseResponse = alipayClient.execute(alipayTradeCloseRequest);
        log.debug("alipay-precreate-alipayTradeClose-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeCloseResponse));
        return alipayTradeCloseResponse;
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
    public AlipayTradeQueryResponse alipayTradeQuery(AliPayConfigReq alipayConfigReq,
        AlipayTradeQueryRequest alipayTradeQueryRequest, AlipayTradeQueryModel alipayTradeQueryModel)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        alipayTradeQueryRequest.setBizModel(alipayTradeQueryModel);
        log.debug("alipay-precreate-alipayTradeQuery-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryModel));
        AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(alipayTradeQueryRequest);
        log.debug("alipay-precreate-alipayTradeQuery-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeQueryResponse));
        return alipayTradeQueryResponse;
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
