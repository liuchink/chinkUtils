package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCouponRuleInfo {

	public MemberPayCouponRuleInfo() {
		this.baseInfo = new MemberPayCouponRuleInfoBaseInfo();
		this.memberRule = new MemberPayCouponRuleInfoMemberRule();
	}

	@JSONField(name = "type")
	private String type;
	@JSONField(name = "base_info")
	private MemberPayCouponRuleInfoBaseInfo baseInfo;
	@JSONField(name = "member_rule")
	private MemberPayCouponRuleInfoMemberRule memberRule;
}
