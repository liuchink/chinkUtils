package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liuchink
 * @since 2019/6/29 22:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class FindCouponCodeResp extends WeChatCommonResp {

	public FindCouponCodeResp() {
		this.card = new FindCouponCodeRespCard();
	}

	@JSONField(name = "card")
	private FindCouponCodeRespCard card;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "can_consume")
	private boolean canConsume;
	@JSONField(name = "user_card_status")
	private String userCardStatus;
}
