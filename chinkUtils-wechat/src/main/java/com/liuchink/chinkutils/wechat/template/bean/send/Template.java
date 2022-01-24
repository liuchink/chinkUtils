package com.liuchink.chinkutils.wechat.template.bean.send;

import java.io.Serializable;

import lombok.Data;

/**
 * 微信模板消息
 *
 * @author liugang
 * @since 2018/1/4 14:59
 */
@Data
public class Template implements Serializable {
	private static final long serialVersionUID = -1317466423499727052L;
	private String openId;
	private String templateId;
	private String url;
	private MiniProgram miniProgram;
	private TemplateContent templateContent;

	public Template() {
		this.templateContent = new TemplateContent();
	}
}
