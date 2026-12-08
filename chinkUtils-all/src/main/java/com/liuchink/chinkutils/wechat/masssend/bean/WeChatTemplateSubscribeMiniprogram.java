package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatTemplateSubscribeMiniprogram {
    @JSONField(name = "appid")
    private String appId;

    @JSONField(name = "pagepath")
    private String pagePath;
}