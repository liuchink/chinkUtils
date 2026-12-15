package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/12/8 8:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class QueryUserCouponsResp extends WechatCouponBaseResp {
    @JSONField(name = "data")
    private List<DataResp> data;
    @JSONField(name = "total_count")
    private Integer totalCount;
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;

    @Data
    public static class DataResp {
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
        private String noCash;
        @JSONField(name = "available_begin_time")
        private String availableBeginTime;
        @JSONField(name = "available_end_time")
        private String availableEndTime;
        @JSONField(name = "singleitem")
        private String singleitem;
        @JSONField(name = "normal_coupon_information")
        private NormalCouponInformation normalCouponInformation;
        @JSONField(name = "out_request_no")
        private String outRequestNo;
        @JSONField(name = "available_balance")
        private String availableBalance;
        @JSONField(name = "business_type")
        private String businessType;
        @JSONField(name = "discount_msg")
        private DiscountMsg discountMsg;

        @Data
        public static class CutToMessage {
            @JSONField(name = "single_price_max")
            private String singlePriceMax;
            @JSONField(name = "cut_to_price")
            private String cutToPrice;
        }

        @Data
        public static class NormalCouponInformation {
            @JSONField(name = "coupon_amount")
            private String couponAmount;
            @JSONField(name = "transaction_minimum")
            private String transactionMinimum;
        }

        @Data
        public static class DiscountMsg {
            @JSONField(name = "discount_amount_max")
            private String discountAmountMax;
            @JSONField(name = "discount_percent")
            private String discountPercent;
            @JSONField(name = "transaction_minimum")
            private String transactionMinimum;
        }
    }
}
