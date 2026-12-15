package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

@Data
public class AbnormalRefundReq {
    @JSONField(name = "refund_id", serialize = false)
    public String refundId;

    @JSONField(name = "out_refund_no")
    public String outRefundNo;

    @JSONField(name = "type")
    public AbnormalReceiveType type;

    @JSONField(name = "bank_type")
    public String bankType;

    @JSONField(name = "bank_account")
    public String bankAccount;

    @JSONField(name = "real_name")
    public String realName;

    public enum AbnormalReceiveType {
        @JSONField(name = "USER_BANK_CARD") USER_BANK_CARD, @JSONField(name = "MERCHANT_BANK_CARD") MERCHANT_BANK_CARD
    }
}
