package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.gson.annotations.Expose;
import lombok.Data;

@Data
public class OrderCloseReq {
    @JSONField(name = "mchid")
    public String mchid;

    @JSONField(name = "out_trade_no", serialize = false)
    @Expose(serialize = false)
    public String outTradeNo;
}