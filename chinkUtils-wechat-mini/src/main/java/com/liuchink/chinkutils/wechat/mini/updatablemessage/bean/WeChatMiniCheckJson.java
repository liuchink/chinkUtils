package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniCheckJson {
    @JSONField(name = "pay_amount")
    private Integer payAmount; // 订单支付金额，单位为分

    @JSONField(name = "pay_time")
    private Integer payTime; // 支付时间，秒级时间戳

    @JSONField(name = "pay_channel")
    private Integer payChannel; // 非必填，订单渠道，0-普通微信支付，1001-支付分
}