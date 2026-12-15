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
public class FindCouponResp extends WechatCouponBaseResp {
    @JSONField(name = "total_count")
    private Integer totalCount;
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "data")
    private List<CouponItem> data;

    @Data
    public static class CouponItem {
        @JSONField(name = "stock_creator_mchid")
        private String stockCreatorMchid;
        @JSONField(name = "stock_id")
        private String stockId;
        @JSONField(name = "coupon_id")
        private String couponId;
        @JSONField(name = "cut_to_message")
        private CutToMessage cutToMessage;
        @JSONField(name = "coupon_name")
        private String couponName;
        @JSONField(name = "status")
        private String status;
        @JSONField(name = "description")
        private String description;
        @JSONField(name = "create_time")
        private String createTime;
        @JSONField(name = "coupon_type")
        private String couponType;
        @JSONField(name = "no_cash")
        private Boolean noCash;
        @JSONField(name = "available_begin_time")
        private String availableBeginTime;
        @JSONField(name = "available_end_time")
        private String availableEndTime;
        @JSONField(name = "singleitem")
        private Boolean singleitem;
        @JSONField(name = "normal_coupon_information")
        private NormalCouponInformation normalCouponInformation;
        @JSONField(name = "out_request_no")
        private String outRequestNo;
        @JSONField(name = "available_balance")
        private Integer availableBalance;
        @JSONField(name = "business_type")
        private String businessType;
        @JSONField(name = "discount_msg")
        private DiscountMsg discountMsg;
    }

    @Data
    public static class CutToMessage {
        @JSONField(name = "single_price_max")
        private Integer singlePriceMax;
        @JSONField(name = "cut_to_price")
        private Integer cutToPrice;
    }

    @Data
    public static class NormalCouponInformation {
        @JSONField(name = "coupon_amount")
        private Integer couponAmount;
        @JSONField(name = "transaction_minimum")
        private Integer transactionMinimum;
    }

    @Data
    public static class DiscountMsg {
        @JSONField(name = "discount_amount_max")
        private Integer discountAmountMax;
        @JSONField(name = "discount_percent")
        private Integer discountPercent;
        @JSONField(name = "transaction_minimum")
        private Integer transactionMinimum;
    }
}
