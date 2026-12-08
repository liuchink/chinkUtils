package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/7/18 16:44
 */
@Data
public class ActivateMemberRequiredFormRichFieldList  {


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
