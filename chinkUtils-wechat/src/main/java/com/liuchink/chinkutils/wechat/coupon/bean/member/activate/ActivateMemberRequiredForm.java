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
public class ActivateMemberRequiredForm implements Serializable {
	private static final long serialVersionUID = -5388261748948899154L;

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
