package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class JsapiPrepayResp extends WechatPayBaseResp {
    @JSONField(name = "prepay_id")
    public String prepayId;
}