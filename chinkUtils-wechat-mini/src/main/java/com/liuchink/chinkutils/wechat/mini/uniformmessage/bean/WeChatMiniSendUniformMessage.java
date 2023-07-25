package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/12/28 13:17
 */
@Data
public class WeChatMiniSendUniformMessage {
	@JSONField(name = "touser")
	private String touser;
	@JSONField(name = "weapp_template_msg")
	private WeChatMiniSendUniformMessageWeAppTemplateMsgResult weAppTemplateMsg;
	@JSONField(name = "mp_template_msg")
	private WeChatMiniSendUniformMessageMpTemplateMsgResult mpTemplateMsg;
}
