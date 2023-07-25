package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;


import com.alibaba.fastjson2.annotation.JSONField;

/**
 * @author liugang
 * @since 2021/12/28 13:18
 */
public class WeChatMiniSendUniformMessageWeAppTemplateMsgResult  {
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
