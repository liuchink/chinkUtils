package com.liuchink.chinkutils.wechat.coupon.bean.member.pay;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/7/2 10:28
 */
@Data
public class MemberPayCouponRuleInfoBaseInfo  {


	public MemberPayCouponRuleInfoBaseInfo() {
		this.listmchid = Lists.newArrayList();
	}

	@JSONField(name = "mchid_list")
	private List<String> listmchid;
	@JSONField(name = "begin_time")
	private Integer beginTime;
	@JSONField(name = "end_time")
	private Integer endTime;
}
