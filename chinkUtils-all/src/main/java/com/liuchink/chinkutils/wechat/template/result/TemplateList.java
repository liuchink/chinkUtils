package com.liuchink.chinkutils.wechat.template.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * TemplateList
 *
 * @author liuchink
 * @since 2019/3/5 10:28
 */
@Data
public class TemplateList  {
	@JSONField(name = "template_id")
	private String templateId;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "primary_industry")
	private String primaryIndustry;
	@JSONField(name = "deputy_industry")
	private String deputyIndustry;
	@JSONField(name = "content")
	private String content;
	@JSONField(name = "example")
	private String example;
}
