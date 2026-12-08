package com.liuchink.chinkutils.wechat.coupon.bean.member.create;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/8/2 14:52
 */
@Data
public class MemberCardBaseInfoPayInfoSwipeCard  {

	@JSONField(name = "is_swipe_card")
	private Boolean isSwipeCard;
}
