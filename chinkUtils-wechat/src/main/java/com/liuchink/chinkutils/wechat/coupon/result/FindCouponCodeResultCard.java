package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2019/6/29 22:48
 */
@Data
@ToString(callSuper = true)
public class FindCouponCodeResultCard  {
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "begin_time")
	private Integer beginTime;
	@JSONField(name = "end_time")
	private Integer endTime;
}
