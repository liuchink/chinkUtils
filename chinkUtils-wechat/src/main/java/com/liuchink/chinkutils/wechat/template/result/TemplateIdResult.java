package com.liuchink.chinkutils.wechat.template.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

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
public class TemplateIdResult extends WeChatCommonResponse {
	@JSONField(name = "template_id")
	private String templateId;
}
