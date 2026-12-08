package com.liuchink.chinkutils.alipay;

import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradeCloseRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.alipay.api.response.AlipayTradeCloseResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.liuchink.chinkutils.alipay.bean.AliPayTradeCloseReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayAppV2Utils {

    /**
     *
     * 下单
     *
     * @param alipayTradeAppPayModel alipayTradeAppPayModel
     *
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:39
     */
    public AlipayTradeAppPayResponse alipayTradeAppPay(AlipayClient alipayClient,
        AlipayTradeAppPayRequest alipayTradeAppPayRequest, AlipayTradeAppPayModel alipayTradeAppPayModel)
        throws AlipayApiException {
        alipayTradeAppPayRequest.setBizModel(alipayTradeAppPayModel);
        log.debug("alipay-app-alipayTradeAppPay-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeAppPayModel));
        AlipayTradeAppPayResponse alipayTradeAppPayResponse = alipayClient.sdkExecute(alipayTradeAppPayRequest);
        log.debug("alipay-app-alipayTradeAppPay-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeAppPayResponse));
        return alipayTradeAppPayResponse;
    }

    /**
     *
     * 订单关闭
     *
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:51
     */
    public AlipayTradeCloseResponse alipayTradeClose(AlipayClient alipayClient,
        AlipayTradeCloseRequest alipayTradeCloseRequest, AliPayTradeCloseReq alipayTradeCloseReq)
        throws AlipayApiException {
        JSONObject bizContent = new JSONObject();
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getTradeNo())) {
            bizContent.put("trade_no", alipayTradeCloseReq.getTradeNo());
        }
        if (CharSequenceUtil.isNotBlank(alipayTradeCloseReq.getOutTradeNo())) {
            bizContent.put("out_trade_no", alipayTradeCloseReq.getOutTradeNo());
        }
        alipayTradeCloseRequest.setBizContent(bizContent.toString());
        log.debug("alipay-app-alipayTradeClose-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseReq));
        AlipayTradeCloseResponse alipayTradeCloseResponse = alipayClient.execute(alipayTradeCloseRequest);
        log.debug("alipay-app-alipayTradeClose-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeCloseResponse));
        return alipayTradeCloseResponse;
    }

    /**
     *
     * 支付查询
     *
     * @param alipayTradeQueryModel alipayTradeQueryModel
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:55
     */
    public AlipayTradeQueryResponse alipayTradeQuery(AlipayClient alipayClient,
        AlipayTradeQueryRequest alipayTradeQueryRequest, AlipayTradeQueryModel alipayTradeQueryModel)
        throws AlipayApiException {
        alipayTradeQueryRequest.setBizModel(alipayTradeQueryModel);
        log.debug("alipay-app-alipayTradeQuery-req:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryModel));
        AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(alipayTradeQueryRequest);
        log.debug("alipay-app-alipayTradeQuery-resp:{}", ChinkFastJson2Utils.toJsonString(alipayTradeQueryResponse));
        return alipayTradeQueryResponse;
    }
}
