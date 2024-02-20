package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/2 10:40
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MemberPayCouponResult extends WeChatCommonResponse {

	public MemberPayCouponResult() {
		this.failMchidList = Lists.newArrayList();
		this.listSuccMchid = Lists.newArrayList();
	}

	@JSONField(name = "rule_id")
	private String ruleId;
	@JSONField(name = "fail_mchid_list")
	private List<MemberPayCouponResultFailMchidList> failMchidList;
	@JSONField(name = "succ_mchid_list")
	private List<String> listSuccMchid;

}
