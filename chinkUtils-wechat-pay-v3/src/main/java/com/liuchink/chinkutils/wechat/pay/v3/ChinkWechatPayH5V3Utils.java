package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.h5.H5Service;
import com.wechat.pay.java.service.payments.h5.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/13 16:11
 */
@Slf4j
public class ChinkWechatPayH5V3Utils {

    /**
     * H5小单
     *
     * @param config config
     * @param prepayRequest prepayRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.payments.jsapi.model.PrepayWithRequestPaymentResponse>
     * @author liugang
     * @since 2025/1/13 16:56
     */
    public WechatPayV3Resp<PrepayResponse> prepayWithRequestPayment(Config config, PrepayRequest prepayRequest) {
        WechatPayV3Resp<PrepayResponse> resp = new WechatPayV3Resp<>();
        H5Service h5Service = new H5Service.Builder().config(config).build();
        try {
            log.debug("wechat-h5-prepayWithRequestPayment-req:{}", ChinkFastJson2Utils.toJsonString(prepayRequest));
            final PrepayResponse prepayResponse = h5Service.prepay(prepayRequest);
            resp.setResult(prepayResponse);
            log.debug("wechat-h5-prepayWithRequestPayment-resp:{}", ChinkFastJson2Utils.toJsonString(prepayResponse));
        } catch (ServiceException exception) {
            log.debug("wechat-h5-prepayWithRequestPayment-resp:{}", exception);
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
        H5Service h5Service = new H5Service.Builder().config(config).build();
        try {
            log.debug("wechat-h5-queryOrderByOutTradeNo-req:{}",
                ChinkFastJson2Utils.toJsonString(queryOrderByOutTradeNoRequest));
            final Transaction transaction = h5Service.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest);
            resp.setResult(transaction);
            log.debug("wechat-h5-queryOrderByOutTradeNo-resp:{}", ChinkFastJson2Utils.toJsonString(transaction));
        } catch (ServiceException exception) {
            log.debug("wechat-h5-queryOrderByOutTradeNo-resp:{}", exception);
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
        H5Service h5Service = new H5Service.Builder().config(config).build();
        try {
            log.debug("wechat-h5-queryOrderById-req:{}", ChinkFastJson2Utils.toJsonString(queryOrderByIdRequest));
            final Transaction transaction = h5Service.queryOrderById(queryOrderByIdRequest);
            resp.setResult(transaction);
            log.debug("wechat-h5-queryOrderById-resp:{}", ChinkFastJson2Utils.toJsonString(transaction));
        } catch (ServiceException exception) {
            log.debug("wechat-h5-queryOrderById-resp:{}", exception);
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
        H5Service h5Service = new H5Service.Builder().config(config).build();
        WechatPayV3Resp<String> resp = new WechatPayV3Resp<>();
        try {
            log.debug("wechat-h5-closeOrder-req:{}", ChinkFastJson2Utils.toJsonString(closeOrderRequest));
            h5Service.closeOrder(closeOrderRequest);
            log.debug("wechat-h5-closeOrder-resp:{}", "success");
        } catch (ServiceException exception) {
            log.debug("wechat-h5-closeOrder-resp:{}", exception);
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
