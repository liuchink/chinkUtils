package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2021/12/28 13:18
 */
@Data
public class WeChatMiniSendUniformMessageMpTemplateMsgResp {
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
