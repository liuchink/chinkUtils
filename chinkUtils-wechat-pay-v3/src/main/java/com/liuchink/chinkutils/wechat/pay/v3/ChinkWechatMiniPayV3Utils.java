package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.JsapiServiceExtension;
import com.wechat.pay.java.service.payments.jsapi.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;
import com.wechat.pay.java.service.refund.RefundService;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.refund.model.QueryByOutRefundNoRequest;
import com.wechat.pay.java.service.refund.model.Refund;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/13 16:11
 */
@Slf4j
public class ChinkWechatMiniPayV3Utils {

    /**
     * 小程序下单
     *
     * @param config config
     * @param prepayRequest prepayRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.payments.jsapi.model.PrepayWithRequestPaymentResponse>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<PrepayWithRequestPaymentResponse> prepayWithRequestPayment(Config config,
        PrepayRequest prepayRequest) {
        WechatPayV3Resp<PrepayWithRequestPaymentResponse> resp = new WechatPayV3Resp<>();
        JsapiServiceExtension jsapiServiceExtension = new JsapiServiceExtension.Builder().config(config).build();
        try {
            final PrepayWithRequestPaymentResponse prepayWithRequestPaymentResponse =
                jsapiServiceExtension.prepayWithRequestPayment(prepayRequest);
            resp.setResult(prepayWithRequestPaymentResponse);
            log.debug("wechat_mini_v3_prepayWithRequestPayment_response:{}", prepayWithRequestPaymentResponse);
        } catch (ServiceException exception) {
            log.debug("wechat_mini_v3_prepayWithRequestPayment_response:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }

    /**
     *
     * 订单查询
     *
     * @param config config
     * @param queryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.payments.model.Transaction>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        WechatPayV3Resp<Transaction> resp = new WechatPayV3Resp<>();
        JsapiService jsapiService = new JsapiService.Builder().config(config).build();
        try {
            final Transaction transaction = jsapiService.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest);
            resp.setResult(transaction);
            log.debug("wechat_mini_v3_queryOrderByOutTradeNo_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_mini_v3_queryOrderByOutTradeNo_response:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }

    /**
     *
     * 订单查询
     *
     * @param config config
     * @param queryOrderByIdRequest queryOrderByOutTradeNoRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.payments.model.Transaction>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<Transaction> queryOrderById(Config config, QueryOrderByIdRequest queryOrderByIdRequest) {
        WechatPayV3Resp<Transaction> resp = new WechatPayV3Resp<>();
        JsapiService jsapiService = new JsapiService.Builder().config(config).build();
        try {
            final Transaction transaction = jsapiService.queryOrderById(queryOrderByIdRequest);
            resp.setResult(transaction);
            log.debug("wechat_mini_v3_queryOrderById_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_mini_v3_queryOrderById_response:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }

    /**
     *
     * 订单关闭
     *
     * @param config config
     * @param closeOrderRequest closeOrderRequest
     *
     * @return void
     * @author liugang
     * @since 2025/1/13 17:00
     */
    public WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        WechatPayV3Resp<String> resp = new WechatPayV3Resp<>();
        JsapiService jsapiService = new JsapiService.Builder().config(config).build();
        try {
            jsapiService.closeOrder(closeOrderRequest);
            log.debug("wechat_mini_v3_closeOrder_response:{}", "success");
        } catch (ServiceException exception) {
            log.debug("wechat_mini_v3_closeOrder_response:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }

}
