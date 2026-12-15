package com.liuchink.chinkutils.all;

import com.liuchink.chinkutils.wechatpay.v3.ChinkWechatPayUtils;
import com.liuchink.chinkutils.wechatpay.v3.bean.coupon.MerchantReq;
import com.liuchink.chinkutils.wechatpay.v3.bean.pay.QueryByWxTradeNoReq;
import com.liuchink.chinkutils.wechatpay.v3.bean.pay.QueryByWxTradeNoResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liuchink
 * @since 2022/2/15 13:27
 */
@Slf4j
public class ChinkWechatPayUtilsTest {
    private static final String MCHID = "1114786443"; // 商户号
    private static final String CERT_SERIAL_NO = "1FCAC65E8A054482CFE2B4B9AA0C41087024FF42"; // 商户API证书序列号
    private static final String PRIVATE_KEY_PATH = "C:\\1114786443_20260706_cert\\apiclient_key.pem"; // 商户私钥文件路径
    private static final String WECHAT_PAY_PUBLIC_KEY_ID = "PUB_KEY_ID_0111147864432026070600381789000612"; // 微信支付公钥ID
    private static final String WECHAT_PAY_PUBLIC_KEY_PATH = "C:\\1114786443_20260706_cert\\pub_key.pem"; // 微信支付公钥

    @Test
    public void queryByWxTradeNo() throws Exception {
        MerchantReq merchantReq = new MerchantReq();
        merchantReq.setMchid(MCHID).setCertificateSerialNo(CERT_SERIAL_NO).setWechatPrivateKey(PRIVATE_KEY_PATH)
            .setWechatpayPublicKey(WECHAT_PAY_PUBLIC_KEY_PATH).setWechatpayPublicKeyId(WECHAT_PAY_PUBLIC_KEY_ID);
        QueryByWxTradeNoReq queryByWxTradeNoReq = new QueryByWxTradeNoReq();
        queryByWxTradeNoReq.setTransactionId("12345");
        queryByWxTradeNoReq.setMchid(MCHID);
        final QueryByWxTradeNoResp queryByWxTradeNoResp =
            ChinkWechatPayUtils.queryByWxTradeNo(merchantReq, queryByWxTradeNoReq);
        log.debug("queryByWxTradeNoResp:{}", queryByWxTradeNoResp);
    }

}
