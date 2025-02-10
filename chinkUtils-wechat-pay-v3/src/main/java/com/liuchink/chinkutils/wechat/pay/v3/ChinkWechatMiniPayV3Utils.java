package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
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
            log.debug("wechat_pay_v3_prepayWithRequestPayment_response:{}", prepayWithRequestPaymentResponse);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_prepayWithRequestPayment_response:{}", exception);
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
        JsapiServiceExtension jsapiServiceExtension = new JsapiServiceExtension.Builder().config(config).build();
        try {
            final Transaction transaction = jsapiServiceExtension.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest);
            resp.setResult(transaction);
            log.debug("wechat_pay_v3_queryOrderByOutTradeNo_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_queryOrderByOutTradeNo_response:{}", exception);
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
        JsapiServiceExtension jsapiServiceExtension = new JsapiServiceExtension.Builder().config(config).build();
        try {
            final Transaction transaction = jsapiServiceExtension.queryOrderById(queryOrderByIdRequest);
            resp.setResult(transaction);
            log.debug("wechat_pay_v3_queryOrderById_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_queryOrderById_response:{}", exception);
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
    public void closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        JsapiServiceExtension jsapiServiceExtension = new JsapiServiceExtension.Builder().config(config).build();
        try {
            jsapiServiceExtension.closeOrder(closeOrderRequest);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_closeOrder_response:{}", exception);
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
        }
    }

    /**
     *
     * 退款申请
     *
     * @param config config
     * @param createRequest createRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.refund.model.Refund>
     * @author liugang
     * @since 2025/1/13 17:19
     */
    public WechatPayV3Resp<Refund> refundCreate(Config config, CreateRequest createRequest) {
        WechatPayV3Resp<Refund> resp = new WechatPayV3Resp<>();
        RefundService refundService = new RefundService.Builder().config(config).build();
        try {
            final Refund refund = refundService.create(createRequest);
            resp.setResult(refund);
            log.debug("wechat_pay_v3_refundCreate_response:{}", refund);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_refundCreate_response:{}", exception);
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
     * 退款查询
     *
     * @param config config
     * @param queryByOutRefundNoRequest createRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.refund.model.Refund>
     * @author liugang
     * @since 2025/1/13 17:19
     */
    public WechatPayV3Resp<Refund> queryByOutRefundNo(Config config, QueryByOutRefundNoRequest queryByOutRefundNoRequest) {
        WechatPayV3Resp<Refund> resp = new WechatPayV3Resp<>();
        RefundService refundService = new RefundService.Builder().config(config).build();
        try {
            final Refund refund = refundService.queryByOutRefundNo(queryByOutRefundNoRequest);
            resp.setResult(refund);
            log.debug("wechat_pay_v3_queryByOutRefundNoe_response:{}", refund);
        } catch (ServiceException exception) {
            log.debug("wechat_pay_v3_queryByOutRefundNo_response:{}", exception);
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
