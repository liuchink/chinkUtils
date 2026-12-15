package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/12/8 10:18
 */
@Data
@Accessors(chain = true)
public class CreateCouponStockReq {
    @JSONField(name = "stock_name")
    private String stockName;
    @JSONField(name = "comment")
    private String comment;
    @JSONField(name = "belong_merchant")
    private String belongMerchant;
    @JSONField(name = "available_begin_time")
    private String availableBeginTime;
    @JSONField(name = "available_end_time")
    private String availableEndTime;
    @JSONField(name = "stock_use_rule")
    private StockUseRule stockUseRule;
    @JSONField(name = "pattern_info")
    private PatternInfo patternInfo;
    @JSONField(name = "coupon_use_rule")
    private CouponUseRule couponUseRule;
    @JSONField(name = "no_cash")
    private Boolean noCash;
    @JSONField(name = "stock_type")
    private StockType stockType;
    @JSONField(name = "out_request_no")
    private String outRequestNo;
    @JSONField(name = "ext_info")
    private String extInfo;

    @Data
    public static class StockUseRule {
        @JSONField(name = "max_coupons")
        private Long maxCoupons;
        @JSONField(name = "max_amount")
        private Long maxAmount;
        @JSONField(name = "max_amount_by_day")
        private Long maxAmountByDay;
        @JSONField(name = "max_coupons_per_user")
        private Long maxCouponsPerUser;
        @JSONField(name = "natural_person_limit")
        private Boolean naturalPersonLimit;
        @JSONField(name = "prevent_api_abuse")
        private Boolean preventApiAbuse;
    }

    @Data
    public static class PatternInfo {
        @JSONField(name = "description")
        private String description;
        @JSONField(name = "merchant_logo")
        private String merchantLogo;
        @JSONField(name = "merchant_name")
        private String merchantName;
        @JSONField(name = "background_color")
        private BackgroundColor backgroundColor;
        @JSONField(name = "coupon_image")
        private String couponImage;
        @JSONField(name = "jump_target")
        private JumpTarget jumpTarget;
        @JSONField(name = "mini_program_appid")
        private String miniProgramAppid;
        @JSONField(name = "mini_program_path")
        private String miniProgramPath;

        public enum BackgroundColor {
            COLOR010, COLOR020, COLOR030, COLOR040, COLOR050, COLOR060, COLOR070, COLOR080, COLOR081, COLOR082,
            COLOR090, COLOR100, COLOR101, COLOR102
        }

        public enum JumpTarget {
            PAYMENT_CODE, MINI_PROGRAM, DEFAULT_PAGE
        }

    }

    @Data
    public static class CouponUseRule {
        @JSONField(name = "coupon_available_time")
        private CouponAvailableTime couponAvailableTime;
        @JSONField(name = "fixed_normal_coupon")
        private FixedNormalCoupon fixedNormalCoupon;
        @JSONField(name = "goods_tag")
        private List<String> goodsTag;
        @JSONField(name = "trade_type")
        private List<TradeType> tradeType;
        @JSONField(name = "combine_use")
        private Boolean combineUse;
        @JSONField(name = "available_items")
        private List<String> availableItems;
        @JSONField(name = "unavailable_items")
        private List<String> unavailableItems;
        @JSONField(name = "available_merchants")
        private List<String> availableMerchants;
        @JSONField(name = "limit_card")
        private LimitCard limitCard;

        @Data
        public static class CouponAvailableTime {
            @JSONField(name = "fix_available_time")
            private FixAvailableTime fixAvailableTime;
            @JSONField(name = "second_day_available")
            private Boolean secondDayAvailable;
            @JSONField(name = "available_time_after_receive")
            private Integer availableTimeAfterReceive;

            @Data
            public static class FixAvailableTime {
                @JSONField(name = "available_week_day")
                private List<Integer> availableWeekDay;
                @JSONField(name = "begin_time")
                private Integer beginTime;
                @JSONField(name = "end_time")
                private Integer endTime;
            }
        }

        @Data
        public static class FixedNormalCoupon {
            @JSONField(name = "coupon_amount")
            private Long couponAmount;
            @JSONField(name = "transaction_minimum")
            private Long transactionMinimum;
        }

        @Data
        public static class LimitCard {
            @JSONField(name = "name")
            private String name;
            @JSONField(name = "bin")
            private List<String> bin;
        }

        public enum TradeType {
            MICROAPP, APPPAY, PPAY, CARD, FACE, OTHER
        }
    }

    public enum StockType {
        NORMAL
    }

}
