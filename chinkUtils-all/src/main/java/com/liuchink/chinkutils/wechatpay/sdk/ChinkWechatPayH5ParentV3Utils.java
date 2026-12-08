package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.partnerpayments.h5.H5Service;
import com.wechat.pay.java.service.partnerpayments.h5.model.*;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayH5ParentV3Utils {

    /**
     * H5小单预支付
     *
     * @param config 微信支付配置
     * @param prepayRequest 预支付请求参数
     * @return 预支付响应结果
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<PrepayResponse> prepayWithRequestPayment(Config config, PrepayRequest prepayRequest) {
        H5Service h5Service = new H5Service.Builder().config(config).build();
        return executeTemplate(prepayRequest, "h5-prepayWithRequestPayment", () -> h5Service.prepay(prepayRequest));
    }

    /**
     * 按商户订单号查询订单
     *
     * @param config 微信支付配置
     * @param queryOrderByOutTradeNoRequest 订单查询请求参数（商户订单号）
     * @return 订单交易信息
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
     * 按微信订单号查询订单
     *
     * @param config 微信支付配置
     * @param queryOrderByIdRequest 订单查询请求参数（微信订单号）
     * @return 订单交易信息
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
     * 关闭订单
     *
     * @param config 微信支付配置
     * @param closeOrderRequest 关闭订单请求参数
     * @return 关闭结果（成功返回空字符串，失败返回异常信息）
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
     * 通用执行模板，统一处理日志、异常和响应封装
     *
     * @param request 请求参数
     * @param logPrefix 日志前缀（用于区分不同接口）
     * @param bizFunc 业务执行逻辑
     * @param <T> 响应数据类型
     * @return 统一封装的响应体
     */
    private static <T> WechatPayV3Resp<T> executeTemplate(Object request, String logPrefix, Supplier<T> bizFunc) {
        WechatPayV3Resp<T> resp = new WechatPayV3Resp<>();
        try {
            // 打印请求日志
            log.debug("wechat-{}-req:{}", logPrefix, ChinkFastJson2Utils.toJsonString(request));
            // 执行核心业务逻辑
            T result = bizFunc.get();
            resp.setResult(result);
            // 打印响应日志
            log.debug("wechat-{}-resp:{}", logPrefix, ChinkFastJson2Utils.toJsonString(result));
        } catch (ServiceException e) {
            // 异常处理：记录异常日志，封装错误信息
            log.debug("wechat-{}-resp error:{}", logPrefix, e.getMessage());
            resp.setErrorCode(e.getErrorCode());
            resp.setErrorMessage(e.getErrorMessage());
            resp.setHttpStatusCode(e.getHttpStatusCode());
            resp.setResponseBody(e.getResponseBody());
        }
        return resp;
    }

}
