package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2019/6/29 22:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class FindCouponCodeResult extends WeChatCommonResponse {

	public FindCouponCodeResult() {
		this.card = new FindCouponCodeResultCard();
	}

	@JSONField(name = "card")
	private FindCouponCodeResultCard card;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "can_consume")
	private boolean canConsume;
	@JSONField(name = "user_card_status")
	private String userCardStatus;
}
