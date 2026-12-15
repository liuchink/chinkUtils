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
public class RestartCouponStockReq {
    @JSONField(name = "stock_id", serialize = false)
    private String stockId;
    @JSONField(name = "stock_creator_mchid")
    private String stockCreatorMchid;
}
