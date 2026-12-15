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
public class SetCallbackResp extends WechatCouponBaseResp {
    /** 修改时间 说明：修改时间 */
    @JSONField(name = "update_time")
    private String updateTime;

    /** 通知地址 说明：通知地址 */
    @JSONField(name = "notify_url")
    private String notifyUrl;
}
