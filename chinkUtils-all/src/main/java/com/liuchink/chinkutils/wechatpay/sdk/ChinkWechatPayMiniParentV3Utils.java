package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.partnerpayments.jsapi.JsapiServiceExtension;
import com.wechat.pay.java.service.partnerpayments.jsapi.model.*;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * 微信支付服务商小程序V3工具类（改造后）
 *
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayMiniParentV3Utils {

    /**
     * 小程序下单
     *
     * @param config 微信支付配置
     * @param prepayRequest 下单请求参数
     * @param requestPaymentAppid 小程序AppId
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<PrepayWithRequestPaymentResponse> prepayWithRequestPayment(Config config,
        PrepayRequest prepayRequest, String requestPaymentAppid) {
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        return executeTemplate(prepayRequest, "mini-prepayWithRequestPayment",
            () -> service.prepayWithRequestPayment(prepayRequest, requestPaymentAppid));
    }

    /**
     * 订单查询（通过商户订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByOutTradeNoRequest 订单查询请求参数（商户订单号）
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        return executeTemplate(queryOrderByOutTradeNoRequest, "mini-queryOrderByOutTradeNo",
            () -> service.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest));
    }

    /**
     * 订单查询（通过微信支付订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByIdRequest 订单查询请求参数（微信订单号）
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderById(Config config,
        QueryOrderByIdRequest queryOrderByIdRequest) {
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        return executeTemplate(queryOrderByIdRequest, "mini-queryOrderById",
            () -> service.queryOrderById(queryOrderByIdRequest));
    }

    /**
     * 订单关闭
     *
     * @param config 微信支付配置
     * @param closeOrderRequest 订单关闭请求参数
     * @return 统一响应体（成功返回空字符串，失败返回异常信息）
     * @author liuchink
     * @since 2025/1/13 17:00
     */
    public static WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        JsapiServiceExtension service = new JsapiServiceExtension.Builder().config(config).build();
        return executeTemplate(closeOrderRequest, "mini-closeOrder", () -> {
            service.closeOrder(closeOrderRequest);
            return "success";
        });
    }

    /**
     * 通用执行模板方法 统一处理日志、异常、响应封装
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
        } catch (ServiceException e) {
            log.debug("wechat-{}-resp error:{}", logPrefix, e.getMessage());
            resp.setErrorCode(e.getErrorCode());
            resp.setErrorMessage(e.getErrorMessage());
            resp.setHttpStatusCode(e.getHttpStatusCode());
            resp.setResponseBody(e.getResponseBody());
        }
        return resp;
    }
}