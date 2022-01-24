package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2018/1/4 13:09
 */
@Data
public class MemberInfoResultUserInfo implements Serializable {
	private static final long serialVersionUID = -7156991881842794386L;

	public MemberInfoResultUserInfo() {
		this.listMemberInfoResultUserInfoCommonFieldList = Lists.newArrayList();
	}

	@JSONField(name = "user_card_status")
	private String userCardStatus;
	@JSONField(name = "common_field_list")
	private List<MemberInfoResultUserInfoCommonFieldList> listMemberInfoResultUserInfoCommonFieldList;
}
