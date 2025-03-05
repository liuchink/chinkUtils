package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.model.Transaction;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.*;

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
public class ChinkWechatNativePayV3Utils {

    /**
     * 扫码下单
     *
     * @param config config
     * @param prepayRequest prepayRequest
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<PrepayResponse> prepay(Config config, PrepayRequest prepayRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        WechatPayV3Resp<PrepayResponse> resp = new WechatPayV3Resp<>();
        try {
            PrepayResponse prepayResponse = nativePayService.prepay(prepayRequest);
            resp.setResult(prepayResponse);
            log.debug("wechat_native_v3_prepay_response:{}", prepayResponse);
        } catch (ServiceException exception) {
            log.debug("wechat_native_v3_prepay_response:{}", exception);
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
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<java.lang.String>
     * @author liugang
     * @since 2025/3/5 14:15
     */
    public WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        WechatPayV3Resp<String> resp = new WechatPayV3Resp<>();
        try {
            nativePayService.closeOrder(closeOrderRequest);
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

    /**
     * 订单查询
     *
     * @param config config
     * @param queryOrderByOutTradeNoRequest prepayRequest
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        WechatPayV3Resp<Transaction> resp = new WechatPayV3Resp<>();
        try {
            Transaction transaction = nativePayService.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest);
            resp.setResult(transaction);
            log.debug("wechat_native_v3_queryOrderByOutTradeNo_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_native_v3_queryOrderByOutTradeNo_response:{}", exception);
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
     * 订单查询
     *
     * @param config config
     * @param queryOrderByIdRequest prepayRequest
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<Transaction> queryOrderById(Config config, QueryOrderByIdRequest queryOrderByIdRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        WechatPayV3Resp<Transaction> resp = new WechatPayV3Resp<>();
        try {
            Transaction transaction = nativePayService.queryOrderById(queryOrderByIdRequest);
            resp.setResult(transaction);
            log.debug("wechat_native_v3_queryOrderById_response:{}", transaction);
        } catch (ServiceException exception) {
            log.debug("wechat_native_v3_queryOrderById_response:{}", exception);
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
