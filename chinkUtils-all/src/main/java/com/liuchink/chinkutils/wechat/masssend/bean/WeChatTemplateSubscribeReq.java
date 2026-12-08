package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatTemplateSubscribeReq {
    @JSONField(name = "touser")
    private String toUser;

    @JSONField(name = "template_id")
    private String templateId;

    @JSONField(name = "url")
    private String url; // 非必填，点击消息跳转链接(需ICP备案)

    @JSONField(name = "miniprogram")
    private WeChatTemplateSubscribeMiniprogram miniprogram; // 非必填

    @JSONField(name = "scene")
    private String scene; // 订阅场景值

    @JSONField(name = "title")
    private String title; // 消息标题(15字以内)

    @JSONField(name = "data")
    private WeChatTemplateSubscribeData data;
}