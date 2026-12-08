package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.partnerpayments.app.AppServiceExtension;
import com.wechat.pay.java.service.partnerpayments.app.model.*;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayAppParentV3Utils {

    /**
     * app下单
     *
     * @param config config
     * @param prepayRequest prepayRequest
     * @param requestPaymentAppid requestPaymentAppid
     * @return com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp<com.wechat.pay.java.service.partnerpayments.app.model.PrepayWithRequestPaymentResponse>
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<PrepayWithRequestPaymentResponse> prepayWithRequestPayment(Config config,
        PrepayRequest prepayRequest, String requestPaymentAppid) {
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        return executeTemplate(prepayRequest, "prepayWithRequestPayment",
            () -> appServiceExtension.prepayWithRequestPayment(prepayRequest, requestPaymentAppid));
    }

    /**
     * 订单查询（通过商户订单号）
     *
     * @param config config
     * @param queryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest
     * @return com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp<com.wechat.pay.java.service.payments.model.Transaction>
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        return executeTemplate(queryOrderByOutTradeNoRequest, "queryOrderByOutTradeNo",
            () -> appServiceExtension.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest));
    }

    /**
     * 订单查询（通过微信订单号）
     *
     * @param config config
     * @param queryOrderByIdRequest queryOrderByIdRequest
     * @return com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp<com.wechat.pay.java.service.payments.model.Transaction>
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderById(Config config,
        QueryOrderByIdRequest queryOrderByIdRequest) {
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        return executeTemplate(queryOrderByIdRequest, "queryOrderById",
            () -> appServiceExtension.queryOrderById(queryOrderByIdRequest));
    }

    /**
     * 订单关闭
     *
     * @param config config
     * @param closeOrderRequest closeOrderRequest
     * @return com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp<java.lang.String>
     * @author liuchink
     * @since 2025/1/13 17:00
     */
    public static WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        AppServiceExtension appServiceExtension = new AppServiceExtension.Builder().config(config).build();
        return executeTemplate(closeOrderRequest, "closeOrder", () -> {
            appServiceExtension.closeOrder(closeOrderRequest);
            return "success";
        });
    }

    /**
     * 通用执行模板，统一处理日志、异常和响应封装
     *
     * @param request 请求参数
     * @param logPrefix 日志前缀
     * @param bizFunc 业务执行函数
     * @param <T> 响应数据类型
     * @return 统一响应体
     */
    private static <T> WechatPayV3Resp<T> executeTemplate(Object request, String logPrefix, Supplier<T> bizFunc) {
        WechatPayV3Resp<T> resp = new WechatPayV3Resp<>();
        try {
            log.debug("wechat-{}-req:{}", logPrefix, ChinkFastJson2Utils.toJsonString(request));
            T result = bizFunc.get();
            resp.setResult(result);
            log.debug("wechat-{}-resp:{}", logPrefix, ChinkFastJson2Utils.toJsonString(result));
        } catch (ServiceException exception) {
            log.debug("wechat-{}-resp error:{}", logPrefix, exception.getMessage());
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
            resp.setHttpStatusCode(exception.getHttpStatusCode());
            resp.setResponseBody(exception.getResponseBody());
        }
        return resp;
    }
}
