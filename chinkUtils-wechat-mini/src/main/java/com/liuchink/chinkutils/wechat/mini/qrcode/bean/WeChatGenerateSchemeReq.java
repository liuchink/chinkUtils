package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGenerateSchemeReq {
    @JSONField(name = "jump_wxa")
    private WeChatJumpWxa jumpWxa; // 非必填，跳转目标小程序信息

    @JSONField(name = "is_expire")
    private Boolean isExpire; // 非必填，是否到期失效

    @JSONField(name = "expire_time")
    private Long expireTime; // 非必填，失效时间，Unix时间戳

    @JSONField(name = "expire_type")
    private Integer expireType; // 非必填，失效类型：0-失效时间，1-失效间隔天数

    @JSONField(name = "expire_interval")
    private Integer expireInterval; // 非必填，失效间隔天数，最长30天
}