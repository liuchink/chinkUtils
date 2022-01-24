package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/17 20:00
 */
@Data
public class MemberCardBonusRule implements Serializable {
	private static final long serialVersionUID = -3914707375222268676L;
	@JSONField(name = "cost_money_unit")
	private Integer costMoneyUnit;
	@JSONField(name = "increase_bonus")
	private Integer increaseBonus;
	@JSONField(name = "max_increase_bonus")
	private Integer maxIncreaseBonus;
	@JSONField(name = "init_increase_bonus")
	private Integer initIncreaseBonus;
	@JSONField(name = "cost_bonus_unit")
	private Integer costBonusUnit;
	@JSONField(name = "reduce_money")
	private Integer reduceMoney;
	@JSONField(name = "least_money_to_use_bonus")
	private Integer leastMoneyToUseBonus;
	@JSONField(name = "max_reduce_bonus")
	private Integer maxReduceBonus;
}
