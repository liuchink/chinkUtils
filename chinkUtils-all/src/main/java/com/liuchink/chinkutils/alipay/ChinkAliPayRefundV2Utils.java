package com.liuchink.chinkutils.alipay;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeFastpayRefundQueryModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradeFastpayRefundQueryRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeFastpayRefundQueryResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author : liugang
 * @since 2022/5/30 14:23
 */
@Slf4j
public class ChinkAliPayRefundV2Utils {

    /**
     *
     * 退款申请
     *
     * @param alipayTradeRefundModel alipayTradeRefundModel
     *
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:51
     */
    public AlipayTradeRefundResponse alipayTradeRefund(AlipayClient alipayClient,
        AlipayTradeRefundRequest alipayTradeRefundRequest, AlipayTradeRefundModel alipayTradeRefundModel)
        throws AlipayApiException {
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
     * @param alipayTradeFastpayRefundQueryModel alipayTradeFastpayRefundQueryModel
     * @return java.lang.String
     * @author liuchink
     * @since 2025/3/5 8:52
     */
    public AlipayTradeFastpayRefundQueryResponse alipayTradeFastpayRefundQuery(AlipayClient alipayClient,
        AlipayTradeFastpayRefundQueryRequest alipayTradeFastpayRefundQueryRequest,
        AlipayTradeFastpayRefundQueryModel alipayTradeFastpayRefundQueryModel) throws AlipayApiException {
        alipayTradeFastpayRefundQueryRequest.setBizModel(alipayTradeFastpayRefundQueryModel);
        log.debug("alipay-alipayTradeRefund-req:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeFastpayRefundQueryRequest));
        AlipayTradeFastpayRefundQueryResponse alipayTradeFastpayRefundQueryResponse =
            alipayClient.execute(alipayTradeFastpayRefundQueryRequest);
        log.debug("alipay-alipayTradeRefund-resp:{}",
            ChinkFastJson2Utils.toJsonString(alipayTradeFastpayRefundQueryResponse));
        return alipayTradeFastpayRefundQueryResponse;
    }
}
