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
public class ActivateMemberRequiredForm  {


	public ActivateMemberRequiredForm() {
		this.listActivateMemberRequiredFormRichFieldList = Lists.newArrayList();
		this.listCommonFieldId = Lists.newArrayList();
	}

	@JSONField(name = "can_modify")
	private Boolean canModify;
	@JSONField(name = "rich_field_list")
	private List<ActivateMemberRequiredFormRichFieldList> listActivateMemberRequiredFormRichFieldList;
	@JSONField(name = "common_field_id_list")
	private List<String> listCommonFieldId;
}
