package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetSpeedResp extends WeChatCommonResp {

    @JSONField(name = "speed")
    private Integer speed; // 群发速度的级别

    @JSONField(name = "realspeed")
    private Integer realSpeed; // 群发速度的真实值 单位：万/分钟
}