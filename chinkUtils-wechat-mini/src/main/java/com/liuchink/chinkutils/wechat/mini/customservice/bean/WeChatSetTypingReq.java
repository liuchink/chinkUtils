package com.liuchink.chinkutils.wechat.mini.customservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatSetTypingReq {
    @JSONField(name = "touser")
    private String toUser; // 用户的OpenID

    @JSONField(name = "command")
    private String command; // Typing 或 CancelTyping

    @JSONField(name = "businessid")
    private String businessId; // 非必填，子商户ID
}