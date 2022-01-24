package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/12/28 13:17
 */
@Data
public class Send implements Serializable {
    private static final long serialVersionUID = -5710097426381689025L;
    @JSONField(name = "touser")
    private String touser;
    @JSONField(name = "weapp_template_msg")
    private SendWeAppTemplateMsg sendWeAppTemplateMsg;
    @JSONField(name = "mp_template_msg")
    private SendMpTemplateMsg sendMpTemplateMsg;
}
