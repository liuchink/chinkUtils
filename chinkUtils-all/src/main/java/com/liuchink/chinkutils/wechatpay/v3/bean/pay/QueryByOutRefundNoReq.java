package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

@Data
public  class QueryByOutRefundNoReq {
    @JSONField(name = "out_refund_no")
    public String outRefundNo;

  }

