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
public class FindCouponStockResp extends WechatCouponBaseResp{
    @JSONField(name = "offset")
    private Integer offset;
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "total_count")
    private Integer totalCount;
    @JSONField(name = "data")
    private List<StockItem> data;

    @Data
    public static class StockItem {
        @JSONField(name = "stock_id")
        private String stockId;
        @JSONField(name = "stock_creator_mchid")
        private String stockCreatorMchid;
        @JSONField(name = "stock_name")
        private String stockName;
        @JSONField(name = "status")
        private String status;
        @JSONField(name = "create_time")
        private String createTime;
        @JSONField(name = "description")
        private String description;
        @JSONField(name = "stock_use_rule")
        private StockUseRule stockUseRule;
        @JSONField(name = "available_begin_time")
        private String availableBeginTime;
        @JSONField(name = "available_end_time")
        private String availableEndTime;
        @JSONField(name = "distributed_coupons")
        private Integer distributedCoupons;
        @JSONField(name = "no_cash")
        private Boolean noCash;
        @JSONField(name = "start_time")
        private String startTime;
        @JSONField(name = "stop_time")
        private String stopTime;
        @JSONField(name = "cut_to_message")
        private CutToMessage cutToMessage;
        @JSONField(name = "singleitem")
        private Boolean singleitem;
        @JSONField(name = "stock_type")
        private String stockType;
        @JSONField(name = "card_id")
        private String cardId;
        @JSONField(name = "business_type")
        private String businessType;
        @JSONField(name = "available_region_list")
        private List<AvailableRegion> availableRegionList;
        @JSONField(name = "available_industry_list")
        private List<String> availableIndustryList;
    }

    @Data
    public static class StockUseRule {
        @JSONField(name = "max_coupons")
        private Integer maxCoupons;
        @JSONField(name = "max_amount")
        private Integer maxAmount;
        @JSONField(name = "max_amount_by_day")
        private Integer maxAmountByDay;
        @JSONField(name = "fixed_normal_coupon")
        private FixedNormalCoupon fixedNormalCoupon;
        @JSONField(name = "max_coupons_per_user")
        private Integer maxCouponsPerUser;
        @JSONField(name = "coupon_type")
        private String couponType;
        @JSONField(name = "goods_tag")
        private List<String> goodsTag;
        @JSONField(name = "trade_type")
        private List<String> tradeType;
        @JSONField(name = "combine_use")
        private Boolean combineUse;
        @JSONField(name = "fixed_discount_coupon")
        private FixedDiscountCoupon fixedDiscountCoupon;
    }

    @Data
    public static class FixedNormalCoupon {
        @JSONField(name = "coupon_amount")
        private Integer couponAmount;
        @JSONField(name = "transaction_minimum")
        private Integer transactionMinimum;
    }

    @Data
    public static class FixedDiscountCoupon {
        @JSONField(name = "discount_amount_max")
        private Integer discountAmountMax;
        @JSONField(name = "discount_percent")
        private Integer discountPercent;
        @JSONField(name = "transaction_minimum")
        private Integer transactionMinimum;
    }

    @Data
    public static class CutToMessage {
        @JSONField(name = "single_price_max")
        private Integer singlePriceMax;
        @JSONField(name = "cut_to_price")
        private Integer cutToPrice;
    }

    @Data
    public static class AvailableRegion {
        @JSONField(name = "type")
        private String type;
        @JSONField(name = "province")
        private String province;
        @JSONField(name = "city")
        private String city;
        @JSONField(name = "district")
        private String district;
        @JSONField(name = "country")
        private String country;
    }
}
