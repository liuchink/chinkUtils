package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.Map;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniSendSubscribeMessageReq {
    @JSONField(name = "touser")
    private String toUser; // 接收者（用户）的 openid

    @JSONField(name = "template_id")
    private String templateId; // 所需下发的订阅模板 id

    @JSONField(name = "page")
    private String page; // 非必填，点击模板卡片后的跳转页面

    @JSONField(name = "data")
    private Map<String, WeChatMiniSubscribeDataItem> data; // 模板内容

    @JSONField(name = "miniprogram_state")
    private String miniprogramState; // developer/trial/formal，默认 formal

    @JSONField(name = "lang")
    private String lang; // zh_CN/en_US/zh_HK/zh_TW，默认 zh_CN
}