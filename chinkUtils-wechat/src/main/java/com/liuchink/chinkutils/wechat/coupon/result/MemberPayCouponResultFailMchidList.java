package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/2 10:41
 */
@Data
public class MemberPayCouponResultFailMchidList implements Serializable {
	private static final long serialVersionUID = -3439203527631665642L;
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
