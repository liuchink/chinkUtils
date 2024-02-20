package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.WeChatCouponCard;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 20:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CouponDetailResult extends WeChatCommonResponse {

	public CouponDetailResult() {
		this.card = new WeChatCouponCard();
	}

	@JSONField(name = "card")
	private WeChatCouponCard card;
	@JSONField(name = "has_share_card")
	private Boolean hasShareCard;
}
