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
public class DestroyCouponCodeResult extends WeChatCommonResponse {

	public DestroyCouponCodeResult() {
		this.card = new DestroyCouponCodeResultCard();
	}

	@JSONField(name = "card")
	private DestroyCouponCodeResultCard card;
	@JSONField(name = "openid")
	private String openid;
}
