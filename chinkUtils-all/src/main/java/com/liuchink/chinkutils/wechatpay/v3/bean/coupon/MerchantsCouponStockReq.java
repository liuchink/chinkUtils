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
public class MerchantsCouponStockReq {
    @JSONField(name = "stock_id")
    private String stockId;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "stock_creator_mchid")
    private String stockCreatorMchid;

    public MerchantsCouponStockReq() {
        this.offset = 0;
        this.limit = 10;
    }
}
