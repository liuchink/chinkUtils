package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCouponRuleInfo implements Serializable {
	private static final long serialVersionUID = 4842925320570610034L;

	public MemberPayCouponRuleInfo() {
		this.memberPayCouponRuleInfoBaseInfo = new MemberPayCouponRuleInfoBaseInfo();
		this.memberPayCouponRuleInfoMemberRule = new MemberPayCouponRuleInfoMemberRule();
	}

	@JSONField(name = "type")
	private String type;
	@JSONField(name = "base_info")
	private MemberPayCouponRuleInfoBaseInfo memberPayCouponRuleInfoBaseInfo;
	@JSONField(name = "member_rule")
	private MemberPayCouponRuleInfoMemberRule memberPayCouponRuleInfoMemberRule;
}
