package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniTemplate {
    @JSONField(name = "priTmplId")
    private String priTmplId; // 模板id，发送订阅消息时所需

    @JSONField(name = "title")
    private String title; // 模板标题

    @JSONField(name = "content")
    private String content; // 模板内容

    @JSONField(name = "example")
    private String example; // 模板内容示例

    @JSONField(name = "type")
    private Integer type; // 模板类型：2-一次性订阅，3-长期订阅

    @JSONField(name = "keywordEnumValueList")
    private List<WeChatMiniKeywordEnumValue> keywordEnumValueList; // 枚举参数值范围
}