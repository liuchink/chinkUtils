package com.liuchink.chinkutils.wechat.coupon.bean.coupon.type;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponAdvancedInfo;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponBaseInfo;

import lombok.Data;

/**
 * 现金券
 *
 * @author liugang
 * @since 2018/6/2516:18
 */
@Data
public class WeChatCouponCash implements Serializable {
	private static final long serialVersionUID = -4740806497183061435L;

	public WeChatCouponCash() {
		this.weChatCouponBaseInfo = new WeChatCouponBaseInfo();
		this.weChatCouponAdvancedInfo = new WeChatCouponAdvancedInfo();
	}

	@JSONField(name = "base_info")
	private WeChatCouponBaseInfo weChatCouponBaseInfo;
	@JSONField(name = "advanced_info")
	private WeChatCouponAdvancedInfo weChatCouponAdvancedInfo;
	@JSONField(name = "least_cost")
	private Integer leastCost;
	@JSONField(name = "reduce_cost")
	private Integer reduceCost;

}
