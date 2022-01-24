package com.liuchink.chinkutils.wechat.coupon.bean.coupon;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 微信卡券信息
 *
 * @author liugang
 * @since 2018/6/2516:11
 */
@Data
public class WeChatCoupon implements Serializable {
	private static final long serialVersionUID = 7702212481649267661L;

	public WeChatCoupon() {
		this.weChatCouponCard = new WeChatCouponCard();
	}

	@JSONField(name = "card")
	private WeChatCouponCard weChatCouponCard;

}
