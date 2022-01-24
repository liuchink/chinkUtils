package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCoupon implements Serializable {
	private static final long serialVersionUID = 2479603271134424541L;

	public MemberPayCoupon() {
		this.memberPayCouponRuleInfo = new MemberPayCouponRuleInfo();
	}

	@JSONField(name = "rule_info")
	private MemberPayCouponRuleInfo memberPayCouponRuleInfo;
}
