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
public class ActivateMemberOptionalForm  {


	public ActivateMemberOptionalForm() {
		this.listCommonFieldId = Lists.newArrayList();
		this.listCustomFieldList = Lists.newArrayList();
	}

	@JSONField(name = "can_modify")
	private Boolean canModify;
	@JSONField(name = "common_field_id_list")
	private List<String> listCommonFieldId;
	@JSONField(name = "custom_field_list")
	private List<String> listCustomFieldList;
}
