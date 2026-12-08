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
public class DestroyCouponCodeResp extends WeChatCommonResp {

	public DestroyCouponCodeResp() {
		this.card = new DestroyCouponCodeRespCard();
	}

	@JSONField(name = "card")
	private DestroyCouponCodeRespCard card;
	@JSONField(name = "openid")
	private String openid;
}
