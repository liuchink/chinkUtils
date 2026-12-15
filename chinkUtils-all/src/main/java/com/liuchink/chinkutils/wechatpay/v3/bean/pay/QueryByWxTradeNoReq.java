package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

@Data
public class QueryByWxTradeNoReq {
    @JSONField(name = "mchid")
    public String mchid;

    @JSONField(name = "transaction_id", serialize = false)
    public String transactionId;
}
