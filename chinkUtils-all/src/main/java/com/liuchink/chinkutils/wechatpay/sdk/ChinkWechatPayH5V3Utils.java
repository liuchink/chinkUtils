package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.h5.H5Service;
import com.wechat.pay.java.service.payments.h5.model.*;
import com.wechat.pay.java.service.payments.model.Transaction;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayH5V3Utils {

    /**
     * H5下单
     *
     * @param config 微信支付配置
     * @param prepayRequest 下单请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<PrepayResponse> prepayWithRequestPayment(Config config, PrepayRequest prepayRequest) {
        H5Service h5Service = new H5Service.Builder().config(config).build();
        return executeTemplate(prepayRequest, "h5-prepayWithRequestPayment", () -> h5Service.prepay(prepayRequest));
    }

    /**
     * 订单查询（通过商户订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByOutTradeNoRequest 查询请求参数（商户订单号）
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        H5Service h5Service = new H5Service.Builder().config(config).build();
        return executeTemplate(queryOrderByOutTradeNoRequest, "h5-queryOrderByOutTradeNo",
            () -> h5Service.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest));
    }

    /**
     * 订单查询（通过微信支付订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByIdRequest 查询请求参数（微信订单号）
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderById(Config config,
        QueryOrderByIdRequest queryOrderByIdRequest) {
        H5Service h5Service = new H5Service.Builder().config(config).build();
        return executeTemplate(queryOrderByIdRequest, "h5-queryOrderById",
            () -> h5Service.queryOrderById(queryOrderByIdRequest));
    }

    /**
     * 订单关闭
     *
     * @param config 微信支付配置
     * @param closeOrderRequest 关闭订单请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 17:00
     */
    public static WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        H5Service h5Service = new H5Service.Builder().config(config).build();
        return executeTemplate(closeOrderRequest, "h5-closeOrder", () -> {
            h5Service.closeOrder(closeOrderRequest);
            return "success";
        });
    }

    /**
     * 通用执行模板，封装日志、异常处理、响应封装逻辑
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
