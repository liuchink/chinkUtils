package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/12/8 10:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MerchantsCouponStockResp extends WechatCouponBaseResp {
    @JSONField(name = "total_count")
    private Integer totalCount;
    @JSONField(name = "data")
    private List<String> data;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "stock_id")
    private String stockId;

}
