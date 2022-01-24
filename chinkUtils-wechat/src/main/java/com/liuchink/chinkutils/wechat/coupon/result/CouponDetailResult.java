package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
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
public class CouponDetailResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4523369088025075072L;

	public CouponDetailResult() {
		this.weChatCouponCard = new WeChatCouponCard();
	}

	@JSONField(name = "card")
	private WeChatCouponCard weChatCouponCard;
	@JSONField(name = "has_share_card")
	private Boolean hasShareCard;
}
