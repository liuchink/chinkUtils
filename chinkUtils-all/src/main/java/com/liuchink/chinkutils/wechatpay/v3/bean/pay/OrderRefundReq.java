package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class OrderRefundReq {
    @JSONField(name = "transaction_id")
    public String transactionId;

    @JSONField(name = "out_trade_no")
    public String outTradeNo;

    @JSONField(name = "out_refund_no")
    public String outRefundNo;

    @JSONField(name = "reason")
    public String reason;

    @JSONField(name = "notify_url")
    public String notifyUrl;

    @JSONField(name = "funds_account")
    public ReqFundsAccount fundsAccount;

    @JSONField(name = "amount")
    public AmountReq amount;

    @JSONField(name = "goods_detail")
    public List<GoodsDetail> goodsDetail;

    public enum ReqFundsAccount {
        @JSONField(name = "AVAILABLE") AVAILABLE, @JSONField(name = "UNSETTLED") UNSETTLED
    }

    public static class AmountReq {
        @JSONField(name = "refund")
        public Long refund;

        @JSONField(name = "from")
        public List<OrderRefundResp.FundsFromItem> from;

        @JSONField(name = "total")
        public Long total;

        @JSONField(name = "currency")
        public String currency;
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
}
