package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 卡券高级信息-使用门槛（条件）字段
 *
 * @author liuchink
 * @since 2018/7/17 9:21
 */
@Data
public class AdvancedInfoUseCondition  {
	@JSONField(name = "accept_category")
	private String acceptCategory;
	@JSONField(name = "reject_category")
	private String rejectCategory;
	@JSONField(name = "least_cost")
	private String leastCost;
	@JSONField(name = "object_use_for")
	private String objectUseFor;
	@JSONField(name = "can_use_with_other_discount")
	private Boolean canUseWithOtherDiscount;
}
