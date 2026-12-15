package com.liuchink.chinkutils.all;

import com.liuchink.chinkutils.wechatpay.v3.ChinkWeChatPayCashCouponsUtils;
import com.liuchink.chinkutils.wechatpay.v3.bean.coupon.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liuchink
 * @since 2022/2/15 13:27
 */
@Slf4j
public class ChinkWeChatPayCashCouponsUtilsTest {
    private static final String MCHID = "1114786443"; // 商户号
    private static final String CERT_SERIAL_NO = "1FCAC65E8A054482CFE2B4B9AA0C41087024FF42"; // 商户API证书序列号
    private static final String PRIVATE_KEY_PATH = "C:\\1114786443_20260706_cert\\apiclient_key.pem"; // 商户私钥文件路径
    private static final String WECHAT_PAY_PUBLIC_KEY_ID = "PUB_KEY_ID_0111147864432026070600381789000612"; // 微信支付公钥ID
    private static final String WECHAT_PAY_PUBLIC_KEY_PATH = "C:\\1114786443_20260706_cert\\pub_key.pem"; // 微信支付公钥

    @Test
    public void createCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        CreateCouponStockReq createCouponStockReq = new CreateCouponStockReq();
        createCouponStockReq.setStockName("123");
        CreateCouponStockReq.StockUseRule stockUseRule = new CreateCouponStockReq.StockUseRule();
        stockUseRule.setMaxAmount(100L);
        createCouponStockReq.setStockUseRule(stockUseRule);
        ChinkWeChatPayCashCouponsUtils.createCouponStock(merchantReq, createCouponStockReq);
    }

    @Test
    public void startCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        StartCouponStockReq startCouponStockReq = new StartCouponStockReq();
        startCouponStockReq.setStockId("23292287");
        startCouponStockReq.setStockCreatorMchid(MCHID);
        ChinkWeChatPayCashCouponsUtils.startCouponStock(merchantReq, startCouponStockReq);
    }

    @Test
    public void pauseCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        PauseCouponStockReq pauseCouponStockReq = new PauseCouponStockReq();
        pauseCouponStockReq.setStockId("23292287");
        pauseCouponStockReq.setStockCreatorMchid(MCHID);
        ChinkWeChatPayCashCouponsUtils.pauseCouponStock(merchantReq, pauseCouponStockReq);
    }

    @Test
    public void restartCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        RestartCouponStockReq restartCouponStockReq = new RestartCouponStockReq();
        restartCouponStockReq.setStockId("23292287");
        restartCouponStockReq.setStockCreatorMchid(MCHID);
        ChinkWeChatPayCashCouponsUtils.restartCouponStock(merchantReq, restartCouponStockReq);
    }

    @Test
    public void findCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        FindCouponStockReq findCouponStockReq = new FindCouponStockReq();
        findCouponStockReq.setStockCreatorMchid(MCHID);
        final FindCouponStockResp findCouponStockResp =
            ChinkWeChatPayCashCouponsUtils.findCouponStock(merchantReq, findCouponStockReq);
        log.debug("findCouponStockResp:{}", findCouponStockResp);
    }

    @Test
    public void detailCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        DetailCouponStockReq detailCouponStockReq = new DetailCouponStockReq();
        detailCouponStockReq.setStockId("23292287");
        detailCouponStockReq.setStockCreatorMchid(MCHID);
        final DetailCouponStockResp detailCouponStockResp =
            ChinkWeChatPayCashCouponsUtils.detailCouponStock(merchantReq, detailCouponStockReq);
        log.debug("detailCouponStock:{}", detailCouponStockResp);
    }

    @Test
    public void merchantsCouponStockReq() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        MerchantsCouponStockReq merchantsCouponStockReq = new MerchantsCouponStockReq();
        merchantsCouponStockReq.setStockId("23292287");
        merchantsCouponStockReq.setStockCreatorMchid(MCHID);
        final MerchantsCouponStockResp merchantsCouponStockResp =
            ChinkWeChatPayCashCouponsUtils.merchantsCouponStock(merchantReq, merchantsCouponStockReq);
        log.debug("merchantsCouponStockReq:{}", merchantsCouponStockResp);
    }

    @Test
    public void itemsCouponStock() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        ItemsCouponStockReq itemsCouponStockReq = new ItemsCouponStockReq();
        itemsCouponStockReq.setStockId("23292287");
        itemsCouponStockReq.setStockCreatorMchid(MCHID);
        final ItemsCouponStockResp itemsCouponStockResp =
            ChinkWeChatPayCashCouponsUtils.itemsCouponStock(merchantReq, itemsCouponStockReq);
        log.debug("itemsCouponStock:{}", itemsCouponStockResp);
    }

    @Test
    public void sendCoupon() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        SendCouponReq sendCouponReq = new SendCouponReq();
        sendCouponReq.setStockId("23292287");
        sendCouponReq.setStockCreatorMchid(MCHID);
        final SendCouponResp sendCouponResp = ChinkWeChatPayCashCouponsUtils.sendCoupon(merchantReq, sendCouponReq);
        log.debug("sendCoupon:{}", sendCouponResp);
    }

    @Test
    public void detailCoupon() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        DetailCouponReq detailCouponReq = new DetailCouponReq();
        detailCouponReq.setCouponId("23292287");
        detailCouponReq.setAppid("23292287");
        detailCouponReq.setOpenid("23292287");
        final DetailCouponResp detailCouponResp =
            ChinkWeChatPayCashCouponsUtils.detailCoupon(merchantReq, detailCouponReq);
        log.debug("detailCoupon:{}", detailCouponResp);
    }

    @Test
    public void queryCallback() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        ChinkWeChatPayCashCouponsUtils.queryCallback(merchantReq);
    }

    @Test
    public void setCallback() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        SetCallbackReq setCallbackReq = new SetCallbackReq();
        setCallbackReq.setMchid(MCHID);
        setCallbackReq
            .setNotifyUrl("https://telgainAdmin.045188.cn/telgain-admin/wechat/verificationEventCallbackNotification");
        ChinkWeChatPayCashCouponsUtils.setCallback(merchantReq, setCallbackReq);
    }

    @Test
    public void queryUserCoupons() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        QueryUserCouponsReq queryUserCouponsReq = new QueryUserCouponsReq();
        queryUserCouponsReq.setCreatorMchid(MCHID);
        queryUserCouponsReq.setOpenid("12345");
        queryUserCouponsReq.setAppid("12345");
        final QueryUserCouponsResp queryUserCouponsResp =
            ChinkWeChatPayCashCouponsUtils.queryUserCoupons(merchantReq, queryUserCouponsReq);
        log.debug("queryUserCouponsResp-{}", queryUserCouponsResp);
    }
}
