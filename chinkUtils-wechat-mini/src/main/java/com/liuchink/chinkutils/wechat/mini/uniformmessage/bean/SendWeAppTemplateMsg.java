package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author liugang
 * @since 2021/12/28 13:18
 */
public class SendWeAppTemplateMsg implements Serializable {
    private static final long serialVersionUID = 5068099626144609441L;
    @JSONField(name = "template_id")
    private String templateId;
    @JSONField(name = "page")
    private String page;
    @JSONField(name = "form_id")
    private String formId;
    @JSONField(name = "data")
    private String data;
    @JSONField(name = "emphasis_keyword")
    private String emphasisKeyword;
}
