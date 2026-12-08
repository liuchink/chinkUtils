package com.liuchink.chinkutils.wechat.coupon.bean.member.create;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/8/2 14:51
 */
@Data
public class MemberCardBaseInfoPayInfo {


	public MemberCardBaseInfoPayInfo() {
		this.memberCardBaseInfoPayInfoSwipeCard = new MemberCardBaseInfoPayInfoSwipeCard();
	}

	@JSONField(name = "swipe_card")
	private MemberCardBaseInfoPayInfoSwipeCard memberCardBaseInfoPayInfoSwipeCard;
}
