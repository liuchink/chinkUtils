package com.liuchink.chinkutils.wechat.coupon.bean.coupon.type;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponAdvancedInfo;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponBaseInfo;

import lombok.Data;

/**
 * 优惠券
 *
 * @author liugang
 * @since 2018/7/17 10:02
 */
@Data
public class WeChatCouponGeneral implements Serializable {
	private static final long serialVersionUID = 241950218530918347L;

	public WeChatCouponGeneral() {
		this.weChatCouponBaseInfo = new WeChatCouponBaseInfo();
		this.weChatCouponAdvancedInfo = new WeChatCouponAdvancedInfo();
	}

	@JSONField(name = "base_info")
	private WeChatCouponBaseInfo weChatCouponBaseInfo;
	@JSONField(name = "advanced_info")
	private WeChatCouponAdvancedInfo weChatCouponAdvancedInfo;
	@JSONField(name = "default_detail")
	private String defaultDetail;
}
