package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class AbnormalRefundResp extends WechatPayBaseResp{
    @JSONField(name = "refund_id")
    public String refundId;

    @JSONField(name = "out_refund_no")
    public String outRefundNo;

    @JSONField(name = "transaction_id")
    public String transactionId;

    @JSONField(name = "out_trade_no")
    public String outTradeNo;

    @JSONField(name = "channel")
    public Channel channel;

    @JSONField(name = "user_received_account")
    public String userReceivedAccount;

    @JSONField(name = "success_time")
    public String successTime;

    @JSONField(name = "create_time")
    public String createTime;

    @JSONField(name = "status")
    public Status status;

    @JSONField(name = "funds_account")
    public FundsAccount fundsAccount;

    @JSONField(name = "amount")
    public Amount amount;

    @JSONField(name = "promotion_detail")
    public List<Promotion> promotionDetail;

    public enum AbnormalReceiveType {
        @JSONField(name = "USER_BANK_CARD") USER_BANK_CARD, @JSONField(name = "MERCHANT_BANK_CARD") MERCHANT_BANK_CARD
    }

    public enum Channel {
        @JSONField(name = "ORIGINAL") ORIGINAL, @JSONField(name = "BALANCE") BALANCE,
        @JSONField(name = "OTHER_BALANCE") OTHER_BALANCE, @JSONField(name = "OTHER_BANKCARD") OTHER_BANKCARD
    }

    public enum Status {
        @JSONField(name = "SUCCESS") SUCCESS, @JSONField(name = "CLOSED") CLOSED,
        @JSONField(name = "PROCESSING") PROCESSING, @JSONField(name = "ABNORMAL") ABNORMAL
    }

    public enum FundsAccount {
        @JSONField(name = "UNSETTLED") UNSETTLED, @JSONField(name = "AVAILABLE") AVAILABLE,
        @JSONField(name = "UNAVAILABLE") UNAVAILABLE, @JSONField(name = "OPERATION") OPERATION,
        @JSONField(name = "BASIC") BASIC, @JSONField(name = "ECNY_BASIC") ECNY_BASIC
    }

    public static class Amount {
        @JSONField(name = "total")
        public Long total;

        @JSONField(name = "refund")
        public Long refund;

        @JSONField(name = "from")
        public List<FundsFromItem> from;

        @JSONField(name = "payer_total")
        public Long payerTotal;

        @JSONField(name = "payer_refund")
        public Long payerRefund;

        @JSONField(name = "settlement_refund")
        public Long settlementRefund;

        @JSONField(name = "settlement_total")
        public Long settlementTotal;

        @JSONField(name = "discount_refund")
        public Long discountRefund;

        @JSONField(name = "currency")
        public String currency;

        @JSONField(name = "refund_fee")
        public Long refundFee;
    }

    public static class Promotion {
        @JSONField(name = "promotion_id")
        public String promotionId;

        @JSONField(name = "scope")
        public PromotionScope scope;

        @JSONField(name = "type")
        public PromotionType type;

        @JSONField(name = "amount")
        public Long amount;

        @JSONField(name = "refund_amount")
        public Long refundAmount;

        @JSONField(name = "goods_detail")
        public List<GoodsDetail> goodsDetail;
    }

    public static class FundsFromItem {
        @JSONField(name = "account")
        public Account account;

        @JSONField(name = "amount")
        public Long amount;
    }

    public enum PromotionScope {
        @JSONField(name = "GLOBAL") GLOBAL, @JSONField(name = "SINGLE") SINGLE
    }

    public enum PromotionType {
        @JSONField(name = "CASH") CASH, @JSONField(name = "NOCASH") NOCASH
    }

    public static class GoodsDetail {
        @JSONField(name = "merchant_goods_id")
        public String merchantGoodsId;

        @JSONField(name = "wechatpay_goods_id")
        public String wechatpayGoodsId;

        @JSONField(name = "goods_name")
        public String goodsName;

        @JSONField(name = "unit_price")
        public Long unitPrice;

        @JSONField(name = "refund_amount")
        public Long refundAmount;

        @JSONField(name = "refund_quantity")
        public Long refundQuantity;
    }

    public enum Account {
        @JSONField(name = "AVAILABLE") AVAILABLE, @JSONField(name = "UNAVAILABLE") UNAVAILABLE
    }
}
