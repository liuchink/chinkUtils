package com.liuchink.chinkutils.wechatpay.v3;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV3Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechatpay.v3.bean.coupon.MerchantReq;
import com.liuchink.chinkutils.wechatpay.v3.bean.pay.*;
import lombok.extern.slf4j.Slf4j;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

/**
 * @author liuchink
 * @since 2025/1/13 16:11
 */
@Slf4j
public class ChinkWechatPayUtils {
    private static final ChinkOkHttpV3Utils CHINK_OKHTTP_V3_UTILS = new ChinkOkHttpV3Utils();
    private static final String HOST = "https://api.mch.weixin.qq.com";

    private ChinkWechatPayUtils() {

    }

    /**
     *
     * JSAPI下单
     *
     * @param merchantReq merchantReq
     * @param jsapiPrepayReq abnormalRefundReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.AbnormalRefundResp
     * @since 2026/12/7 17:40
     */
    public static JsapiPrepayResp jsapiPrepay(MerchantReq merchantReq, JsapiPrepayReq jsapiPrepayReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(jsapiPrepayReq);
        String uri = "/v3/pay/transactions/jsapi";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("jsapiPrepay-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("jsapiPrepay-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final JsapiPrepayResp jsapiPrepayResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        jsapiPrepayResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return jsapiPrepayResp;
    }

    /**
     *
     * APP下单
     *
     * @param merchantReq merchantReq
     * @param appPrepayReq abnormalRefundReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.AbnormalRefundResp
     * @since 2026/12/7 17:40
     */
    public static AppPrepayResp appPrepay(MerchantReq merchantReq, AppPrepayReq appPrepayReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(appPrepayReq);
        String uri = "/v3/pay/transactions/app";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("appPrepay-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("appPrepay-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final AppPrepayResp appPrepayResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        appPrepayResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return appPrepayResp;
    }

    /**
     *
     * H5下单
     *
     * @param merchantReq merchantReq
     * @param h5PrepayReq h5PrepayReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.AbnormalRefundResp
     * @since 2026/12/7 17:40
     */
    public static H5PrepayResp h5Prepay(MerchantReq merchantReq, H5PrepayReq h5PrepayReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(h5PrepayReq);
        String uri = "/v3/pay/transactions/h5";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("h5Prepay-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("h5Prepay-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final H5PrepayResp h5PrepayResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        h5PrepayResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return h5PrepayResp;
    }

    /**
     *
     * Native下单
     *
     * @param merchantReq merchantReq
     * @param nativePrepayReq nativePrepayReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.AbnormalRefundResp
     * @since 2026/12/7 17:40
     */
    public static NativePrepayResp nativePrepay(MerchantReq merchantReq, NativePrepayReq nativePrepayReq)
        throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(nativePrepayReq);
        String uri = "/v3/pay/transactions/native";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("nativePrepay-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("nativePrepay-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final NativePrepayResp nativePrepayResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        nativePrepayResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return nativePrepayResp;
    }

    /**
     * 微信支付订单号查询订单
     *
     * @param merchantReq merchantReq
     * @param queryByWxTradeNoReq queryByWxTradeNoReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.pay.QueryByWxTradeNoResp
     * @since 2026/12/9 14:46
     */
    public static QueryByWxTradeNoResp queryByWxTradeNo(MerchantReq merchantReq,
        QueryByWxTradeNoReq queryByWxTradeNoReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(queryByWxTradeNoReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("transaction_id");
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/pay/transactions/id/" + queryByWxTradeNoReq.getTransactionId() + "?"
            + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("queryByWxTradeNo-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("queryByWxTradeNo-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final QueryByWxTradeNoResp queryByWxTradeNoResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        queryByWxTradeNoResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return queryByWxTradeNoResp;
    }

    /**
     * 商户订单号查询订单
     *
     * @param merchantReq merchantReq
     * @param queryByOutTradeNoReq queryByOutTradeNoReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.pay.QueryByOutTradeNoResp
     * @since 2026/12/9 14:46
     */
    public static QueryByOutTradeNoResp queryByOutTradeNo(MerchantReq merchantReq,
        QueryByOutTradeNoReq queryByOutTradeNoReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(queryByOutTradeNoReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("out_trade_no");
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/pay/transactions/out-trade-no/" + queryByOutTradeNoReq.getOutTradeNo() + "?"
            + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("queryByOutTradeNo-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("queryByOutTradeNo-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final QueryByOutTradeNoResp queryByOutTradeNoResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        queryByOutTradeNoResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return queryByOutTradeNoResp;
    }

    /**
     *
     * 关闭订单
     *
     * @param merchantReq merchantReq
     * @param orderCloseReq orderCloseReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.WechatPayBaseResp
     * @since 2026/12/7 17:40
     */
    public static WechatPayBaseResp orderClose(MerchantReq merchantReq, OrderCloseReq orderCloseReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(orderCloseReq);
        String uri = "/v3/pay/transactions/out-trade-no/" + orderCloseReq.getOutTradeNo() + "/close";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("orderClose-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("orderClose-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final WechatPayBaseResp wechatPayBaseResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        wechatPayBaseResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return wechatPayBaseResp;
    }

    /**
     *
     * 退款申请
     *
     * @param merchantReq merchantReq
     * @param orderRefundReq orderCloseReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.WechatPayBaseResp
     * @since 2026/12/7 17:40
     */
    public static OrderRefundResp orderRefund(MerchantReq merchantReq, OrderRefundReq orderRefundReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(orderRefundReq);
        String uri = "/v3/refund/domestic/refunds";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("orderRefund-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("orderRefund-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final OrderRefundResp orderRefundResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        orderRefundResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return orderRefundResp;
    }

    /**
     * 查询单笔退款（通过商户退款单号）
     *
     * @param merchantReq merchantReq
     * @param queryByOutRefundNoReq queryByOutRefundNoReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.pay.QueryByOutRefundNoResp
     * @since 2026/12/9 14:46
     */
    public static QueryByOutRefundNoResp queryByOutRefundNo(MerchantReq merchantReq,
        QueryByOutRefundNoReq queryByOutRefundNoReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/refund/domestic/refunds/" + queryByOutRefundNoReq.getOutRefundNo();
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("queryByOutRefundNo-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("queryByOutRefundNo-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final QueryByOutRefundNoResp queryByOutRefundNoResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        queryByOutRefundNoResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return queryByOutRefundNoResp;
    }

    /**
     *
     * 发起异常退款
     *
     * @param merchantReq merchantReq
     * @param abnormalRefundReq abnormalRefundReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.AbnormalRefundResp
     * @since 2026/12/7 17:40
     */
    public static AbnormalRefundResp abnormalRefund(MerchantReq merchantReq, AbnormalRefundReq abnormalRefundReq)
        throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(abnormalRefundReq);
        String uri = "/v3/refund/domestic/refunds/" + abnormalRefundReq.getRefundId() + "/apply-abnormal-refund";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("abnormalRefund-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("abnormalRefund-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final AbnormalRefundResp abnormalRefundResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        abnormalRefundResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return abnormalRefundResp;
    }
}