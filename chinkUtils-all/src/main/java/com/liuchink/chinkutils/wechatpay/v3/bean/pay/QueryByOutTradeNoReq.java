package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class QueryByOutTradeNoReq {
    @SerializedName("mchid")
    @Expose(serialize = false)
    public String mchid;

    @SerializedName("out_trade_no")
    @Expose(serialize = false)
    public String outTradeNo;
}
