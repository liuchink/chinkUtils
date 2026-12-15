package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liuchink
 * @since 2026/12/8 10:18
 */
@Data
@Accessors(chain = true)
public class DetailCouponReq {
    @JSONField(name = "coupon_id")
    private String couponId;
    @JSONField(name = "openid")
    private String openid;
    @JSONField(name = "appid")
    private String appid;
}
