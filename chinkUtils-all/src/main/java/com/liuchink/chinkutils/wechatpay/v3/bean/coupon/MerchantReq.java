package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liuchink
 * @since 2026/12/7 17:31
 */
@Data
@Accessors(chain = true)
public class MerchantReq {
    private String mchid;
    private String certificateSerialNo;
    private String wechatPrivateKey;
    private String wechatpayPublicKey;
    private String wechatpayPublicKeyId;
}
