package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatTemplateSubscribeContent {
    @JSONField(name = "value")
    private String value; // 消息文本(200字内)

    @JSONField(name = "color")
    private String color; // 非必填，字体颜色
}