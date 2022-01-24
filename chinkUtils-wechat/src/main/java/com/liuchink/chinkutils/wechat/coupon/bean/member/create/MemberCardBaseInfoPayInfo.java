package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/8/2 14:51
 */
@Data
public class MemberCardBaseInfoPayInfo {
	private static final long serialVersionUID = -2752681936950643225L;

	public MemberCardBaseInfoPayInfo() {
		this.memberCardBaseInfoPayInfoSwipeCard = new MemberCardBaseInfoPayInfoSwipeCard();
	}

	@JSONField(name = "swipe_card")
	private MemberCardBaseInfoPayInfoSwipeCard memberCardBaseInfoPayInfoSwipeCard;
}
