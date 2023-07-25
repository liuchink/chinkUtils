package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/2 10:41
 */
@Data
public class MemberPayCouponResultFailMchidList  {
	@JSONField(name = "mchid")
	private String mchId;
	@JSONField(name = "errcode")
	private String errCode;
	@JSONField(name = "errmsg")
	private String errMsg;
	@JSONField(name = "occupy_rule_id")
	private String occupyRuleId;
	@JSONField(name = "occupy_appid")
	private String occupyAppid;
}
