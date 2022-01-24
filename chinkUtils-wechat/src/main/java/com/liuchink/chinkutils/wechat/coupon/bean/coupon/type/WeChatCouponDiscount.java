package com.liuchink.chinkutils.wechat.coupon.bean.coupon.type;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponAdvancedInfo;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponBaseInfo;

import lombok.Data;

/**
 * 折扣券
 *
 * @author liugang
 * @since 2018/7/17 9:57
 */
@Data
public class WeChatCouponDiscount implements Serializable {
	private static final long serialVersionUID = -2281546195789918907L;

	public WeChatCouponDiscount() {
		this.weChatCouponBaseInfo = new WeChatCouponBaseInfo();
		this.weChatCouponAdvancedInfo = new WeChatCouponAdvancedInfo();
	}

	@JSONField(name = "base_info")
	private WeChatCouponBaseInfo weChatCouponBaseInfo;
	@JSONField(name = "advanced_info")
	private WeChatCouponAdvancedInfo weChatCouponAdvancedInfo;
	@JSONField(name = "discount")
	private Integer discount;
}
