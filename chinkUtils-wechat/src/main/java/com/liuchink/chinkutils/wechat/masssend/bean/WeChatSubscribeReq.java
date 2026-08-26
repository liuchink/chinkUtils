package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 13:51
 */
@Data
public class WeChatSubscribeReq {
    @JSONField(name = "touser")
    private String touser;
    @JSONField(name = "template_id")
    private String templateId;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "miniprogram")
    private WeChatSubscribeMiniprogramReq weChatSubscribeMiniprogramReq;
    @JSONField(name = "scene")
    private String scene;
    @JSONField(name = "title")
    private String title;
    @JSONField(name = "data")
    private WeChatSubscribeDataReq weChatSubscribeDataReq;
}
