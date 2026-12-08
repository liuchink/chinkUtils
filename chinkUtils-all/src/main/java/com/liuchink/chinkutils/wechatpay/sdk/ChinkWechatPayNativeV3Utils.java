package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.payments.model.Transaction;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.*;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * 微信支付V3 Native支付工具类
 *
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayNativeV3Utils {

    /**
     * 扫码下单
     *
     * @param config 微信支付配置
     * @param prepayRequest 下单请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<PrepayResponse> prepay(Config config, PrepayRequest prepayRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        return executeTemplate(prepayRequest, "native-prepay", () -> nativePayService.prepay(prepayRequest));
    }

    /**
     * 订单关闭
     *
     * @param config 微信支付配置
     * @param closeOrderRequest 关单请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/3/5 14:15
     */
    public static WechatPayV3Resp<String> closeOrder(Config config, CloseOrderRequest closeOrderRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        return executeTemplate(closeOrderRequest, "native-closeOrder", () -> {
            nativePayService.closeOrder(closeOrderRequest);
            return "success";
        });
    }

    /**
     * 订单查询（通过商户订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByOutTradeNoRequest 订单查询请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderByOutTradeNo(Config config,
        QueryOrderByOutTradeNoRequest queryOrderByOutTradeNoRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        return executeTemplate(queryOrderByOutTradeNoRequest, "native-queryOrderByOutTradeNo",
            () -> nativePayService.queryOrderByOutTradeNo(queryOrderByOutTradeNoRequest));
    }

    /**
     * 订单查询（通过微信订单号）
     *
     * @param config 微信支付配置
     * @param queryOrderByIdRequest 订单查询请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 16:56
     */
    public static WechatPayV3Resp<Transaction> queryOrderById(Config config,
        QueryOrderByIdRequest queryOrderByIdRequest) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        return executeTemplate(queryOrderByIdRequest, "native-queryOrderById",
            () -> nativePayService.queryOrderById(queryOrderByIdRequest));
    }

    /**
     * 通用执行模板，统一日志、异常处理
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
            // 打印请求日志
            log.debug("wechat-{}-req:{}", logPrefix, ChinkFastJson2Utils.toJsonString(request));
            // 执行核心业务逻辑
            T result = bizFunc.get();
            resp.setResult(result);
            // 打印响应日志
            log.debug("wechat-{}-resp:{}", logPrefix, ChinkFastJson2Utils.toJsonString(result));
        } catch (ServiceException exception) {
            // 异常日志&响应赋值
            log.debug("wechat-{}-resp error:{}", logPrefix, exception.getMessage());
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
            resp.setHttpStatusCode(exception.getHttpStatusCode());
            resp.setResponseBody(exception.getResponseBody());
        }
        return resp;
    }
}