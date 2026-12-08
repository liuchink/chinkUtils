package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatCurrentSelfMenuSubButtonListResp {
    @JSONField(name = "type")
    private String type;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "key")
    private String key;
    @JSONField(name = "value")
    private String value;
    @JSONField(name = "news_info")
    private WeChatCurrentSelfMenuSubButtonListNewsInfoResp weChatCurrentSelfMenuSubButtonListNewsInfoResp;
}
