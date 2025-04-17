package com.liuchink.chinkutils.alipay;

import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradePagePayModel;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeCloseRequest;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeCloseResponse;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import com.liuchink.chinkutils.alipay.bean.AliPayPageExcuteMethod;
import com.liuchink.chinkutils.alipay.bean.AliPayTradeCloseReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayPageUtils {

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradePagePayModel alipayTradePagePayModel
     *
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:39
     */
    public AlipayTradePagePayResponse alipayTradePagePay(AliPayConfigReq alipayConfigReq,
        AlipayTradePagePayRequest alipayTradePagePayRequest, AlipayTradePagePayModel alipayTradePagePayModel,
        AliPayPageExcuteMethod aliPayPageExcuteMethod) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(getAlipayConfig(alipayConfigReq));
        alipayTradePagePayRequest.setBizModel(alipayTradePagePayModel);
        log.debug("alipay-page-alipayTradePagePay-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradePagePayModel));
        AlipayTradePagePayResponse alipayTradePagePayResponse =
            alipayClient.pageExecute(alipayTradePagePayRequest, aliPayPageExcuteMethod.getValue());
        log.debug("wechat-page-alipayTradePagePay-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradePagePayResponse));
        return alipayTradePagePayResponse;
    }

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradePagePayModel alipayTradePagePayModel
     *
     * @return java.lang.String
     * @author liugang
     * @since 2025/3/5 8:39
     */
    public AlipayTradePagePayResponse alipayTradePagePay(AliPayConfigReq alipayConfigReq,
        AlipayTradePagePayRequest alipayTradePagePayRequest, AlipayTradePagePayModel alipayTradePagePayModel)
        throws AlipayApiException {
        return alipayTradePagePay(alipayConfigReq, alipayTradePagePayRequest, alipayTradePagePayModel,
            AliPayPageExcuteMethod.POST);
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
        log.debug("alipay-page-alipayTradeClose-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseReq));
        AlipayTradeCloseResponse alipayTradeCloseResponse = alipayClient.execute(alipayTradeCloseRequest);
        log.debug("wechat-page-alipayTradeClose-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseResponse));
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
        log.debug("alipay-page-alipayTradeQuery-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryModel));
        AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(alipayTradeQueryRequest);
        log.debug("alipay-page-alipayTradeQuery-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryResponse));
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
