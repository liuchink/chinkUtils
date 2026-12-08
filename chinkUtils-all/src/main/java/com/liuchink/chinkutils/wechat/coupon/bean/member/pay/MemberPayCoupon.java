package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCoupon {

	public MemberPayCoupon() {
		this.ruleInfo = new MemberPayCouponRuleInfo();
	}

	@JSONField(name = "rule_info")
	private MemberPayCouponRuleInfo ruleInfo;
}
