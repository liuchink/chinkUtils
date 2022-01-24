package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author liugang
 * @since 2021/12/28 13:18
 */
public class SendMpTemplateMsg implements Serializable {
    private static final long serialVersionUID = 4572214254497832520L;
    @JSONField(name = "appid")
    private String appid;
    @JSONField(name = "template_id")
    private String templateId;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "miniprogram")
    private String miniprogram;
    @JSONField(name = "data")
    private String data;
}
