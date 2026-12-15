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
public class FindCouponReq {
    @JSONField(name = "openid")
    private String openid;
    @JSONField(name = "appid")
    private String appid;
    @JSONField(name = "stock_id")
    private String stockId;
    @JSONField(name = "status")
    private String status;
    @JSONField(name = "business_type")
    private String businessType;
    @JSONField(name = "creator_mchid")
    private String creatorMchid;
    @JSONField(name = "available_mchid")
    private String availableMchid;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;

    public FindCouponReq() {
        this.offset = 0;
        this.limit = 10;
    }
}
