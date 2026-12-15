package com.liuchink.chinkutils.wechatpay.v3.bean.coupon;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @author liuchink
 * @since 2026/12/7 16:11
 */
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
public class SetCallbackReq {
    /**
     * 商户号 说明：微信支付商户号
     */
    @JSONField(name = "mchid")
    private String mchid;

    /**
     * 通知url地址 说明：支付通知商户url地址
     */
    @JSONField(name = "notify_url")
    private String notifyUrl;

    /**
     * 回调开关 说明：true-开启推送；false-停止推送
     */
    @JSONField(name = "switch")
    private Boolean _switch;

    public SetCallbackReq() {
        this.set_switch(true);
    }
}
