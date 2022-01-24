package com.liuchink.chinkutils.wechat.template.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * TemplateList
 *
 * @author liugang
 * @since 2019/3/5 10:28
 */
@Data
public class TemplateList implements Serializable {
	private static final long serialVersionUID = 5387055849893372379L;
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
