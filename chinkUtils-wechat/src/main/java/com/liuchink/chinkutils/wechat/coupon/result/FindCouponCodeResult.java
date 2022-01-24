package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class FindCouponCodeResult extends WeChatCommonResult {
	private static final long serialVersionUID = 2710747232034483444L;

	public FindCouponCodeResult() {
		this.findCouponCodeResultCard = new FindCouponCodeResultCard();
	}

	@JSONField(name = "card")
	private FindCouponCodeResultCard findCouponCodeResultCard;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "can_consume")
	private boolean canConsume;
	@JSONField(name = "user_card_status")
	private String userCardStatus;
}
