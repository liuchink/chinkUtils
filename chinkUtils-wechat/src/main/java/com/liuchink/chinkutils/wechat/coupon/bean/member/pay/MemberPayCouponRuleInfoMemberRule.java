package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCouponRuleInfoMemberRule implements Serializable {
	private static final long serialVersionUID = 8770599255417784803L;
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "least_cost")
	private Integer leastCost;
	@JSONField(name = "max_cost")
	private Integer maxCost;
	@JSONField(name = "jump_url")
	private String jumpUrl;
}
