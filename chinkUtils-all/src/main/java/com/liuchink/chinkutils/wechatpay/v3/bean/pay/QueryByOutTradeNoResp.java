package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class QueryByOutTradeNoResp extends WechatPayBaseResp {
    @JSONField(name = "appid")
    public String appid;

    @JSONField(name = "mchid")
    public String mchid;

    @JSONField(name = "out_trade_no")
    public String outTradeNo;

    @JSONField(name = "transaction_id")
    public String transactionId;

    @JSONField(name = "trade_type")
    public String tradeType;

    @JSONField(name = "trade_state")
    public String tradeState;

    @JSONField(name = "trade_state_desc")
    public String tradeStateDesc;

    @JSONField(name = "bank_type")
    public String bankType;

    @JSONField(name = "attach")
    public String attach;

    @JSONField(name = "success_time")
    public String successTime;

    @JSONField(name = "payer")
    public CommRespPayerInfo payer;

    @JSONField(name = "amount")
    public CommRespAmountInfo amount;

    @JSONField(name = "scene_info")
    public CommRespSceneInfo sceneInfo;

    @JSONField(name = "promotion_detail")
    public List<PromotionDetail> promotionDetail;

    public static class CommRespPayerInfo {
        @JSONField(name = "openid")
        public String openid;
    }

    public static class CommRespAmountInfo {
        @JSONField(name = "total")
        public Long total;

        @JSONField(name = "payer_total")
        public Long payerTotal;

        @JSONField(name = "currency")
        public String currency;

        @JSONField(name = "payer_currency")
        public String payerCurrency;
    }

    public static class CommRespSceneInfo {
        @JSONField(name = "device_id")
        public String deviceId;
    }

    public static class PromotionDetail {
        @JSONField(name = "coupon_id")
        public String couponId;

        @JSONField(name = "name")
        public String name;

        @JSONField(name = "scope")
        public String scope;

        @JSONField(name = "type")
        public String type;

        @JSONField(name = "amount")
        public Long amount;

        @JSONField(name = "stock_id")
        public String stockId;

        @JSONField(name = "wechatpay_contribute")
        public Long wechatpayContribute;

        @JSONField(name = "merchant_contribute")
        public Long merchantContribute;

        @JSONField(name = "other_contribute")
        public Long otherContribute;

        @JSONField(name = "currency")
        public String currency;

        @JSONField(name = "goods_detail")
        public List<GoodsDetailInPromotion> goodsDetail;
    }

    public static class GoodsDetailInPromotion {
        @JSONField(name = "goods_id")
        public String goodsId;

        @JSONField(name = "quantity")
        public Long quantity;

        @JSONField(name = "unit_price")
        public Long unitPrice;

        @JSONField(name = "discount_amount")
        public Long discountAmount;

        @JSONField(name = "goods_remark")
        public String goodsRemark;
    }
}
