package com.liuchink.chinkutils.wechat.coupon.bean.coupon;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 微信卡券信息
 *
 * @author liuchink
 * @since 2018/6/2516:11
 */
@Data
public class WeChatCoupon  {

	public WeChatCoupon() {
		this.weChatCouponCard = new WeChatCouponCard();
	}

	@JSONField(name = "card")
	private WeChatCouponCard weChatCouponCard;

}
