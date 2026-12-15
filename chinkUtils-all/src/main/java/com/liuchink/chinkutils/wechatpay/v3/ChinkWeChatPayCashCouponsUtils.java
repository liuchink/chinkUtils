package com.liuchink.chinkutils.wechatpay.v3;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV3Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechatpay.v3.bean.coupon.*;
import lombok.extern.slf4j.Slf4j;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

/**
 * @author liuchink
 * @since 2026/6/12 14:33
 */
@Slf4j
public class ChinkWeChatPayCashCouponsUtils {
    private static final ChinkOkHttpV3Utils CHINK_OKHTTP_V3_UTILS = new ChinkOkHttpV3Utils();
    private static final String HOST = "https://api.mch.weixin.qq.com";

    private ChinkWeChatPayCashCouponsUtils() {

    }

    /**
     *
     * 创建代金券批次
     *
     * @param merchantReq merchantReq
     * @param createCouponStockReq createCouponStockReq
     *
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.CreateCouponStockResp
     * @since 2026/12/8 10:32
     */
    public static CreateCouponStockResp createCouponStock(MerchantReq merchantReq,
        CreateCouponStockReq createCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(createCouponStockReq);
        String uri = "/v3/marketing/favor/coupon-stocks";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        log.debug("createCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("createCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final CreateCouponStockResp createCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        createCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return createCouponStockResp;
    }

    /**
     *
     * 激活代金券批次
     *
     * @param merchantReq merchantReq
     * @param startCouponStockReq createCouponStockReq
     *
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.CreateCouponStockResp
     * @since 2026/12/8 10:32
     */
    public static StartCouponStockResp startCouponStock(MerchantReq merchantReq,
        StartCouponStockReq startCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(startCouponStockReq);
        String uri = "/v3/marketing/favor/stocks/" + startCouponStockReq.getStockId() + "/start";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        log.debug("startCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("startCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final StartCouponStockResp startCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        startCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return startCouponStockResp;
    }

    /**
     *
     * 暂停代金券批次
     *
     * @param merchantReq merchantReq
     * @param pauseCouponStockReq createCouponStockReq
     *
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.CreateCouponStockResp
     * @since 2026/12/8 10:32
     */
    public static PauseCouponStockResp pauseCouponStock(MerchantReq merchantReq,
        PauseCouponStockReq pauseCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(pauseCouponStockReq);
        String uri = "/v3/marketing/favor/stocks/" + pauseCouponStockReq.getStockId() + "/pause";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        log.debug("pauseCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("pauseCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final PauseCouponStockResp pauseCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        pauseCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return pauseCouponStockResp;
    }

    /**
     *
     * 暂停代金券批次
     *
     * @param merchantReq merchantReq
     * @param restartCouponStockReq createCouponStockReq
     *
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.CreateCouponStockResp
     * @since 2026/12/8 10:32
     */
    public static RestartCouponStockResp restartCouponStock(MerchantReq merchantReq,
        RestartCouponStockReq restartCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(restartCouponStockReq);
        String uri = "/v3/marketing/favor/stocks/" + restartCouponStockReq.getStockId() + "/restart";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        log.debug("restartCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("restartCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final RestartCouponStockResp restartCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        restartCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return restartCouponStockResp;
    }

    /**
     *
     * 条件查询批次列表
     *
     * @param merchantReq merchantReq
     * @param findCouponStockReq findCouponStockReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.FindCouponStockResp
     * @since 2026/12/8 13:56
     */
    public static FindCouponStockResp findCouponStock(MerchantReq merchantReq, FindCouponStockReq findCouponStockReq)
        throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(findCouponStockReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/stocks?" + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("findCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("findCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final FindCouponStockResp findCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        findCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return findCouponStockResp;
    }

    /**
     *
     * 查询批次详情
     *
     * @param merchantReq merchantReq
     * @param detailCouponStockReq detailCouponStockReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.DetailCouponStockResp
     * @since 2026/12/8 14:01
     */
    public static DetailCouponStockResp detailCouponStock(MerchantReq merchantReq,
        DetailCouponStockReq detailCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(detailCouponStockReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("stock_id");
        String method = "GET";
        String reqBody = "";
        String uri =
            "/v3/marketing/favor/stocks/" + detailCouponStockReq.getStockId() + "?" + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("detailCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("detailCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final DetailCouponStockResp detailCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        detailCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return detailCouponStockResp;
    }

    /**
     * 查询代金券可用商户
     *
     * @param merchantReq merchantReq
     * @param merchantsCouponStockReq merchantsCouponStockReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.MerchantsCouponStockResp
     * @since 2026/12/8 14:24
     */
    public static MerchantsCouponStockResp merchantsCouponStock(MerchantReq merchantReq,
        MerchantsCouponStockReq merchantsCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(merchantsCouponStockReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("stock_id");
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/stocks/" + merchantsCouponStockReq.getStockId() + "/merchants?"
            + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("merchantsCouponStockReq-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("merchantsCouponStockReq-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final MerchantsCouponStockResp merchantsCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        merchantsCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return merchantsCouponStockResp;
    }

    /**
     *
     * 查询代金券可用单品
     *
     * @param merchantReq merchantReq
     * @param itemsCouponStockReq itemsCouponStockReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.MerchantsCouponStockResp
     * @since 2026/12/8 15:01
     */
    public static ItemsCouponStockResp itemsCouponStock(MerchantReq merchantReq,
        ItemsCouponStockReq itemsCouponStockReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(itemsCouponStockReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("stock_id");
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/stocks/" + itemsCouponStockReq.getStockId() + "/items?"
            + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("itemsCouponStock-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("itemsCouponStock-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final ItemsCouponStockResp itemsCouponStockResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        itemsCouponStockResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return itemsCouponStockResp;
    }

    /**
     *
     * 根据商户号查用户的券
     *
     * @param merchantReq merchantReq
     * @param queryUserCouponsReq queryUserCouponsReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.QueryUserCouponsResp
     * @since 2026/12/8 9:40
     */
    public static QueryUserCouponsResp queryUserCoupons(MerchantReq merchantReq,
        QueryUserCouponsReq queryUserCouponsReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(queryUserCouponsReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("openid");
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/users/" + queryUserCouponsReq.getOpenid() + "/coupons?"
            + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("queryUserCoupons-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("queryUserCoupons-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final QueryUserCouponsResp queryUserCouponsResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        queryUserCouponsResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return queryUserCouponsResp;
    }

    /**
     *
     * 发送卡券
     *
     * @param merchantReq merchantReq
     * @param sendCouponReq sendCouponReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.SendCouponResp
     * @since 2026/12/8 17:16
     */
    public static SendCouponResp sendCoupon(MerchantReq merchantReq, SendCouponReq sendCouponReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(sendCouponReq);
        String uri = "/v3/marketing/favor/users/" + sendCouponReq.getOpenid() + "/coupons";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        log.debug("sendCoupon-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("sendCoupon-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final SendCouponResp sendCouponResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        sendCouponResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return sendCouponResp;
    }

    /**
     *
     * 查询代金券详情
     *
     * @param merchantReq merchantReq
     * @param detailCouponReq detailCouponReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.DetailCouponResp
     * @since 2026/12/8 17:27
     */
    public static DetailCouponResp detailCoupon(MerchantReq merchantReq, DetailCouponReq detailCouponReq)
        throws Exception {
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(detailCouponReq));
        Map<String, Object> mapParams = new HashMap<>(jsonObject);
        mapParams.remove("openid");
        mapParams.remove("coupon_id");
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/users/" + detailCouponReq.getOpenid() + "/coupons/"
            + detailCouponReq.getCouponId() + "?" + WXPayUtility.urlEncode(mapParams);
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        log.debug("detailCoupon-req:url:{},body:{}", HOST + uri, reqBody);
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("detailCoupon-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final DetailCouponResp detailCouponResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        detailCouponResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return detailCouponResp;
    }

    /**
     *
     * 查询代金券消息通知地址
     *
     * @param merchantReq merchantReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.CallbackResp
     * @since 2026/12/7 16:28
     */
    public static QueryCallbackResp queryCallback(MerchantReq merchantReq) throws Exception {
        PrivateKey wechatPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "GET";
        String reqBody = "";
        String uri = "/v3/marketing/favor/callbacks?mchid=" + merchantReq.getMchid();
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), wechatPrivateKey, method, uri, reqBody);
        log.debug("queryCallback-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.get(HOST + uri, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("queryCallback-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final QueryCallbackResp queryCallbackResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        queryCallbackResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return queryCallbackResp;
    }

    /**
     *
     * 设置代金券消息通知地址
     *
     * @param merchantReq merchantReq
     * @param setCallbackReq setCallbackReq
     *
     * @return com.liuchink.chinkutils.wechatpay.v3.bean.coupon.SetCallbackResp
     * @since 2026/12/7 17:40
     */
    public static SetCallbackResp setCallback(MerchantReq merchantReq, SetCallbackReq setCallbackReq) throws Exception {
        PrivateKey merchantPrivateKey = WXPayUtility.loadPrivateKeyFromPath(merchantReq.getWechatPrivateKey());
        PublicKey wechatPublicKey = WXPayUtility.loadPublicKeyFromPath(merchantReq.getWechatpayPublicKey());
        String method = "POST";
        String reqBody = ChinkFastJson2Utils.toJsonStringByNoNull(setCallbackReq);
        String uri = "/v3/marketing/favor/callbacks";
        String authorization = WXPayUtility.buildAuthorization(merchantReq.getMchid(),
            merchantReq.getCertificateSerialNo(), merchantPrivateKey, method, uri, reqBody);
        log.debug("setCallback-req:url:{},body:{}", HOST + uri, reqBody);
        ChinkOkHttpV3Utils.Options options = ChinkOkHttpV3Utils.Options.builder().header("Authorization", authorization)
            .header("Accept", "application/json").header("Content-Type", "application/json").build();
        final HttpResponse httpResponse = CHINK_OKHTTP_V3_UTILS.postJson(HOST + uri, reqBody, options);
        String respBody = httpResponse.getResult().getBody();
        log.debug("setCallback-resp:{}", respBody);
        if (httpResponse.getStatus().getCode() > 200 && httpResponse.getStatus().getCode() < 300) {
            WXPayUtility.validateResponse(merchantReq.getWechatpayPublicKeyId(), wechatPublicKey,
                httpResponse.getStatus().getHeaders(), respBody);
        }
        final SetCallbackResp callbackResp =
            JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<>() {});
        callbackResp.setHttpStatusCode(httpResponse.getStatus().getCode());
        return callbackResp;
    }

}
