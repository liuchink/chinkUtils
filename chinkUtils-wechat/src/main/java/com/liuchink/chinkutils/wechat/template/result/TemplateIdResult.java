package com.liuchink.chinkutils.wechat.template.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获得模板ID返回结果
 *
 * @author liugang
 * @since 2019/3/5 10:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class TemplateIdResult extends WeChatCommonResult {
	private static final long serialVersionUID = -5838994985805667872L;
	@JSONField(name = "template_id")
	private String templateId;
}
