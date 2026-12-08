package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCouponRuleInfoMemberRule  {

	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "least_cost")
	private Integer leastCost;
	@JSONField(name = "max_cost")
	private Integer maxCost;
	@JSONField(name = "jump_url")
	private String jumpUrl;
}
