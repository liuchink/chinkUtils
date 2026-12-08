package com.liuchink.chinkutils.wechat.template.bean.send;

import lombok.Data;

/**
 * 微信模板消息
 *
 * @author liuchink
 * @since 2018/1/4 14:59
 */
@Data
public class Template  {
	private String openId;
	private String templateId;
	private String url;
	private MiniProgram miniProgram;
	private TemplateContent templateContent;

	public Template() {
		this.templateContent = new TemplateContent();
	}
}
