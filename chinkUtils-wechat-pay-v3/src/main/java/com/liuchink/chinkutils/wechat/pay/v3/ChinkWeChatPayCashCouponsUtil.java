package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.cashcoupons.CashCouponsService;
import com.wechat.pay.java.service.cashcoupons.model.*;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * @author liugang
 * @since 2026/6/12 14:33
 */
@Slf4j
public class ChinkWeChatPayCashCouponsUtil {
    private ChinkWeChatPayCashCouponsUtil() {

    }

    /**
     *
     * 查询代金券消息通知地址
     *
     * @param config config
     * @param queryCallbackRequest queryCallbackRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.cashcoupons.model.Callback>
     * @author liugang
     * @since 2026/6/15 8:33
     */
    public static WechatPayV3Resp<Callback> queryCallback(Config config, QueryCallbackRequest queryCallbackRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(queryCallbackRequest, "queryCallback",
            () -> cashCouponsService.queryCallback(queryCallbackRequest));
    }

    /**
     *
     * 设置代金券消息通知地址
     *
     * @param config config
     * @param setCallbackRequest setCallbackRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.cashcoupons.model.Callback>
     * @author liugang
     * @since 2026/6/15 8:33
     */
    public static WechatPayV3Resp<SetCallbackResponse> setCallback(Config config,
        SetCallbackRequest setCallbackRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(setCallbackRequest, "queryCallback",
            () -> cashCouponsService.setCallback(setCallbackRequest));
    }

    /**
     *
     * 根据过滤条件查询用户的券
     *
     * @param config config
     * @param listCouponsByFilterRequest setCallbackRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.cashcoupons.model.Callback>
     * @author liugang
     * @since 2026/6/15 8:33
     */
    public static WechatPayV3Resp<CouponCollection> listCouponsByFilter(Config config,
        ListCouponsByFilterRequest listCouponsByFilterRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(listCouponsByFilterRequest, "listCouponsByFilter",
            () -> cashCouponsService.listCouponsByFilter(listCouponsByFilterRequest));
    }

    /**
     *
     * 发放指定批次的代金券
     *
     * @param config config
     * @param sendCouponRequest setCallbackRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.cashcoupons.model.Callback>
     * @author liugang
     * @since 2026/6/15 8:33
     */
    public static WechatPayV3Resp<SendCouponResponse> sendCoupon(Config config, SendCouponRequest sendCouponRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(sendCouponRequest, "sendCoupon", () -> cashCouponsService.sendCoupon(sendCouponRequest));
    }

    /**
     *
     * 查询代金券详情
     *
     * @param config config
     * @param queryCouponRequest setCallbackRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp<com.wechat.pay.java.service.cashcoupons.model.Callback>
     * @author liugang
     * @since 2026/6/15 8:33
     */
    public static WechatPayV3Resp<Coupon> queryCoupon(Config config, QueryCouponRequest queryCouponRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(queryCouponRequest, "queryCoupon",
            () -> cashCouponsService.queryCoupon(queryCouponRequest));
    }

    /**
     * 创建代金券批次
     *
     * @param config 微信支付配置
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<CreateCouponStockResponse> createCouponStock(Config config,
        CreateCouponStockRequest createCouponStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "createCouponStock",
            () -> cashCouponsService.createCouponStock(createCouponStockRequest));
    }

    /**
     * 查询代金券可用商户
     *
     * @param config 微信配置
     * @param listAvailableMerchantsRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<AvailableMerchantCollection> listAvailableMerchants(Config config,
        ListAvailableMerchantsRequest listAvailableMerchantsRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "listAvailableMerchants",
            () -> cashCouponsService.listAvailableMerchants(listAvailableMerchantsRequest));
    }

    /**
     * 查询可核销商品编码
     *
     * @param config 微信配置
     * @param listAvailableSingleitemsRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<AvailableSingleitemCollection> listAvailableSingleitems(Config config,
        ListAvailableSingleitemsRequest listAvailableSingleitemsRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "listAvailableSingleitems",
            () -> cashCouponsService.listAvailableSingleitems(listAvailableSingleitemsRequest));
    }

    /**
     * 条件查询批次列表
     *
     * @param config 微信配置
     * @param listStocksRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<StockCollection> listStocks(Config config, ListStocksRequest listStocksRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "listStocks",
            () -> cashCouponsService.listStocks(listStocksRequest));
    }

    /**
     * 暂停批次
     *
     * @param config 微信配置
     * @param pauseStockRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<PauseStockResponse> pauseStock(Config config, PauseStockRequest pauseStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "pauseStock",
            () -> cashCouponsService.pauseStock(pauseStockRequest));
    }

    /**
     * 查询批次详情
     *
     * @param config 微信配置
     * @param queryStockRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<Stock> queryStock(Config config, QueryStockRequest queryStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "queryStock",
            () -> cashCouponsService.queryStock(queryStockRequest));
    }

    /**
     * 下载批次退款明细
     *
     * @param config 微信配置
     * @param refundFlowRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<RefundFlowResponse> refundFlow(Config config, RefundFlowRequest refundFlowRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "refundFlow",
            () -> cashCouponsService.refundFlow(refundFlowRequest));
    }

    /**
     * 重启批次
     *
     * @param config 微信配置
     * @param restartStockRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<RestartStockResponse> restartStock(Config config,
        RestartStockRequest restartStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "restartStock",
            () -> cashCouponsService.restartStock(restartStockRequest));
    }

    /**
     * 激活开启批次
     *
     * @param config 微信配置
     * @param startStockRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<StartStockResponse> startStock(Config config, StartStockRequest startStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "startStock",
            () -> cashCouponsService.startStock(startStockRequest));
    }

    /**
     * 终止批次
     *
     * @param config 微信配置
     * @param stopStockRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<StopStockResponse> stopStock(Config config, StopStockRequest stopStockRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "stopStock", () -> cashCouponsService.stopStock(stopStockRequest));
    }

    /**
     * 下载批次核销明细
     *
     * @param config 微信配置
     * @param useFlowRequest 请求参数
     * @return 统一响应体
     * @author liugang
     * @since 2026/6/15
     */
    public static WechatPayV3Resp<UseFlowResponse> useFlow(Config config, UseFlowRequest useFlowRequest) {
        CashCouponsService cashCouponsService = new CashCouponsService.Builder().config(config).build();
        return executeTemplate(cashCouponsService, "useFlow", () -> cashCouponsService.useFlow(useFlowRequest));
    }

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
