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
public class SendCouponReq {
    @JSONField(name = "openid", serialize = false)
    private String openid;
    @JSONField(name = "stock_id")
    private String stockId;
    @JSONField(name = "out_request_no")
    private String outRequestNo;
    @JSONField(name = "appid")
    private String appid;
    @JSONField(name = "stock_creator_mchid")
    private String stockCreatorMchid;
    @JSONField(name = "coupon_value")
    private Integer couponValue;
    @JSONField(name = "coupon_minimum")
    private Integer couponMinimum;
}
