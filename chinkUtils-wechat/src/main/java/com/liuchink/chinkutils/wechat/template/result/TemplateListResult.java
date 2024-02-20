package com.liuchink.chinkutils.wechat.template.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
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
public class TemplateListResult extends WeChatCommonResponse {

	public TemplateListResult() {
		this.listTemplateList = Lists.newArrayList();
	}

	@JSONField(name = "template_list")
	private List<TemplateList> listTemplateList;
}
