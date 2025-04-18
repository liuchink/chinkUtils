package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.app.AppService;
import com.wechat.pay.java.service.payments.app.AppServiceExtension;
import com.wechat.pay.java.service.payments.app.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/13 16:11
 */
@Slf4j
public class ChinkWechatPayAppV3Utils {

    /**
     * app下单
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
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        try {
            log.debug("wechat-app-prepayWithRequestPayment-req:{}", ChinkFastJson2Utils.toJsonString(prepayRequest));
            final PrepayWithRequestPaymentResponse prepayWithRequestPaymentResponse =
                appServiceExtension.prepayWithRequestPayment(prepayRequest);
            resp.setResult(prepayWithRequestPaymentResponse);
            log.debug("wechat-app-prepayWithRequestPayment-resp:{}",
                ChinkFastJson2Utils.toJsonString(prepayWithRequestPaymentResponse));
        } catch (ServiceException exception) {
            log.debug("wechat-app-prepayWithRequestPayment-resp:{}", exception);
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
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        try {
            log.debug("wechat-app-queryOrderByOutTradeNo-req:{}",
                ChinkFastJson2Utils.toJsonString(queryOrderByOutTradeNoRequest));
            final Transaction transaction = appServiceExtension.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest);
            resp.setResult(transaction);
            log.debug("wechat-app-queryOrderByOutTradeNo-resp:{}", ChinkFastJson2Utils.toJsonString(transaction));
        } catch (ServiceException exception) {
            log.debug("wechat-app-queryOrderByOutTradeNo-resp:{}", exception);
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
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        try {
            log.debug("wechat-app-queryOrderById-req:{}", ChinkFastJson2Utils.toJsonString(queryOrderByIdRequest));
            final Transaction transaction = appServiceExtension.queryOrderById(queryOrderByIdRequest);
            resp.setResult(transaction);
            log.debug("wechat-app-queryOrderById-resp:{}", ChinkFastJson2Utils.toJsonString(transaction));
        } catch (ServiceException exception) {
            log.debug("wechat-app-queryOrderById-resp:{}", exception);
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
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        try {
            log.debug("wechat-app-closeOrder-req:{}", ChinkFastJson2Utils.toJsonString(closeOrderRequest));
            appServiceExtension.closeOrder(closeOrderRequest);
            log.debug("wechat-app-closeOrder-resp:{}", "success");
        } catch (ServiceException exception) {
            log.debug("wechat-app-closeOrder-resp:{}", exception);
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
