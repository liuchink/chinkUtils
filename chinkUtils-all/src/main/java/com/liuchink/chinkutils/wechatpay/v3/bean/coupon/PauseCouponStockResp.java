package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/12/8 10:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class PauseCouponStockResp extends WechatCouponBaseResp {
    @JSONField(name = "pause_time")
    private String pauseTime;
    @JSONField(name = "stock_id")
    private String stockId;
}
