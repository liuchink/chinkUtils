package com.liuchink.chinkutils.wechat.mini.uniformmessage.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 15:22
 */
@Data
@ToString(callSuper = true)
public class WeChatSendMessageReq {
	@JSONField(name = "template_id")
	private String templateId;
	@JSONField(name = "page")
	private String page;
	@JSONField(name = "touser")
	private String touser;
	@JSONField(name = "data")
	private String data;
	@JSONField(name = "miniprogram_state")
	private String miniprogramState;
	@JSONField(name = "lang")
	private String lang;

	public WeChatSendMessageReq() {
		this.lang = "zh_CN";
	}
}
