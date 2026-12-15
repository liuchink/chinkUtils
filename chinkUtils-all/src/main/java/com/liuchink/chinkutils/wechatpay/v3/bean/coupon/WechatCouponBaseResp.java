package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import lombok.Data;

/**
 * @author liuchink
 * @since 2025/1/13 16:25
 */
@Data
public class WechatCouponBaseResp {
    private Integer httpStatusCode;
    private String code;
    private String message;

    public WechatCouponBaseResp() {
        this.code = "0";
        this.message = "请求成功";
    }
}
