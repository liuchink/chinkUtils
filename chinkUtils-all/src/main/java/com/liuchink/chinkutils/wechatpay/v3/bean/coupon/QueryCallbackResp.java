package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/12/7 16:11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class QueryCallbackResp extends WechatCouponBaseResp {
    @JSONField(name = "notify_url")
    private String notifyUrl;
    @JSONField(name = "mchid")
    private String mchid;
}
