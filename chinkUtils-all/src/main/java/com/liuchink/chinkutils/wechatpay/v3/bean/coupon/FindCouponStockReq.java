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
public class FindCouponStockReq {
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "stock_creator_mchid")
    private String stockCreatorMchid;

    public FindCouponStockReq() {
        this.offset = 0;
        this.limit = 10;
    }
}
