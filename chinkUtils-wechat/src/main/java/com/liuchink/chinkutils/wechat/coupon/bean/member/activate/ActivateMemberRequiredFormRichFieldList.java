package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/18 16:44
 */
@Data
public class ActivateMemberRequiredFormRichFieldList implements Serializable {
	private static final long serialVersionUID = 1322703277526828406L;

	public ActivateMemberRequiredFormRichFieldList() {
		this.listValues = Lists.newArrayList();
	}

	@JSONField(name = "type")
	private String type;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "values")
	private List<String> listValues;
}
