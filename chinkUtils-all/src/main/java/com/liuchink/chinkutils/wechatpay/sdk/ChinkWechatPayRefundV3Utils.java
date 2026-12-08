package com.liuchink.chinkutils.wechatpay.sdk;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechatpay.sdk.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.refund.RefundService;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.refund.model.QueryByOutRefundNoRequest;
import com.wechat.pay.java.service.refund.model.Refund;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Deprecated
@Slf4j
public class ChinkWechatPayRefundV3Utils {

    /**
     * 退款申请
     *
     * @param config 微信支付配置
     * @param createRequest 退款创建请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 17:19
     */
    public static WechatPayV3Resp<Refund> refundCreate(Config config, CreateRequest createRequest) {
        RefundService refundService = new RefundService.Builder().config(config).build();
        return executeTemplate(createRequest, "refundCreate", () -> refundService.create(createRequest));
    }

    /**
     * 退款查询
     *
     * @param config 微信支付配置
     * @param queryByOutRefundNoRequest 外部退款单号查询请求参数
     * @return 统一响应体
     * @author liuchink
     * @since 2025/1/13 17:19
     */
    public static WechatPayV3Resp<Refund> queryByOutRefundNo(Config config,
        QueryByOutRefundNoRequest queryByOutRefundNoRequest) {
        RefundService refundService = new RefundService.Builder().config(config).build();
        return executeTemplate(queryByOutRefundNoRequest, "queryByOutRefundNo",
            () -> refundService.queryByOutRefundNo(queryByOutRefundNoRequest));
    }

    /**
     * 通用执行模板方法 统一处理日志打印、业务执行、异常捕获和响应封装
     *
     * @param request 请求参数对象
     * @param logPrefix 日志前缀标识
     * @param bizFunc 业务执行函数
     * @param <T> 响应数据类型
     * @return 统一封装的响应体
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