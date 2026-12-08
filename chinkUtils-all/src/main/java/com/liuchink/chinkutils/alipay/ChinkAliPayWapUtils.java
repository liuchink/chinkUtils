package com.liuchink.chinkutils.alipay;

import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.domain.AlipayTradeWapPayModel;
import com.alipay.api.request.AlipayTradeCloseRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeCloseResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.alipay.api.response.AlipayTradeWapPayResponse;
import com.liuchink.chinkutils.alipay.bean.AliPayConfigReq;
import com.liuchink.chinkutils.alipay.bean.AliPayPageExcuteMethod;
import com.liuchink.chinkutils.alipay.bean.AliPayTradeCloseReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Deprecated
@Slf4j
public class ChinkAliPayWapUtils {

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeWapPayModel alipayTradeWapPayModel
     *
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:39
     */
    @Deprecated
    public AlipayTradeWapPayResponse alipayTradeWapPay(AliPayConfigReq alipayConfigReq,
        AlipayTradeWapPayRequest alipayTradeWapPayRequest, AlipayTradeWapPayModel alipayTradeWapPayModel,
        AliPayPageExcuteMethod aliPayPageExcuteMethod) throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(ChinkAliPayBaseUtils.getAlipayConfig(alipayConfigReq));
        alipayTradeWapPayRequest.setBizModel(alipayTradeWapPayModel);
        log.debug("alipay-wap-alipayTradeWapPay-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeWapPayModel));
        AlipayTradeWapPayResponse alipayTradeWapPayResponse =
            alipayClient.pageExecute(alipayTradeWapPayRequest, aliPayPageExcuteMethod.getValue());
        log.debug("alipay-wap-alipayTradeWapPay-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeWapPayResponse));
        return alipayTradeWapPayResponse;
    }

    /**
     *
     * 下单
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeWapPayModel alipayTradeWapPayModel
     *
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:39
     */
    @Deprecated
    public AlipayTradeWapPayResponse alipayTradeWapPay(AliPayConfigReq alipayConfigReq,
        AlipayTradeWapPayRequest alipayTradeWapPayRequest, AlipayTradeWapPayModel alipayTradeWapPayModel)
        throws AlipayApiException {
        return alipayTradeWapPay(alipayConfigReq, alipayTradeWapPayRequest, alipayTradeWapPayModel,
            AliPayPageExcuteMethod.POST);
    }

    /**
     *
     * 订单关闭
     *
     * @param alipayConfigReq alipayConfigReq
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:51
     */
    @Deprecated
    public AlipayTradeCloseResponse alipayTradeClose(AliPayConfigReq alipayConfigReq,
        AlipayTradeCloseRequest alipayTradeCloseRequest, AliPayTradeCloseReq alipayTradeCloseReq)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(ChinkAliPayBaseUtils.getAlipayConfig(alipayConfigReq));
        JSONObject bizContent = new JSONObject();
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getTradeNo())) {
            bizContent.put("trade_no", alipayTradeCloseReq.getTradeNo());
        }
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getOutTradeNo())) {
            bizContent.put("out_trade_no", alipayTradeCloseReq.getOutTradeNo());
        }
        alipayTradeCloseRequest.setBizContent(bizContent.toString());
        log.debug("alipay-wap-alipayTradeClose-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseReq));
        AlipayTradeCloseResponse alipayTradeCloseResponse = alipayClient.pageExecute(alipayTradeCloseRequest);
        log.debug("alipay-wap-alipayTradeClose-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseResponse));
        return alipayTradeCloseResponse;
    }

    /**
     *
     * 支付查询
     *
     * @param alipayConfigReq alipayConfigReq
     * @param alipayTradeQueryModel alipayTradeQueryModel
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:55
     */
    @Deprecated
    public AlipayTradeQueryResponse alipayTradeQuery(AliPayConfigReq alipayConfigReq,
        AlipayTradeQueryRequest alipayTradeQueryRequest, AlipayTradeQueryModel alipayTradeQueryModel)
        throws AlipayApiException {
        AlipayClient alipayClient = new DefaultAlipayClient(ChinkAliPayBaseUtils.getAlipayConfig(alipayConfigReq));
        alipayTradeQueryRequest.setBizModel(alipayTradeQueryModel);
        log.debug("alipay-wap-alipayTradeQuery-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryModel));
        AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(alipayTradeQueryRequest);
        log.debug("alipay-wap-alipayTradeQuery-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryResponse));
        return alipayTradeQueryResponse;
    }
}
