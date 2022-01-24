package com.liuchink.chinkutils.wechat.coupon.bean.coupon.type;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponAdvancedInfo;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponBaseInfo;

import lombok.Data;

/**
 * 兑换券
 *
 * @author liugang
 * @since 2018/7/17 10:00
 */
@Data
public class WeChatCouponGift implements Serializable {
	private static final long serialVersionUID = -8106378658681759012L;

	public WeChatCouponGift() {
		this.weChatCouponBaseInfo = new WeChatCouponBaseInfo();
		this.weChatCouponAdvancedInfo = new WeChatCouponAdvancedInfo();
	}

	@JSONField(name = "base_info")
	private WeChatCouponBaseInfo weChatCouponBaseInfo;
	@JSONField(name = "advanced_info")
	private WeChatCouponAdvancedInfo weChatCouponAdvancedInfo;
	@JSONField(name = "gift")
	private String gift;
}
