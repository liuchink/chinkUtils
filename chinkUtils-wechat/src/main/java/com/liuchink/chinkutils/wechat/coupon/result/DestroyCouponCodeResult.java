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
public class DestroyCouponCodeResult extends WeChatCommonResult {
	private static final long serialVersionUID = -864125872523413635L;

	public DestroyCouponCodeResult() {
		this.destroyCouponCodeResultCard = new DestroyCouponCodeResultCard();
	}

	@JSONField(name = "card")
	private DestroyCouponCodeResultCard destroyCouponCodeResultCard;
	@JSONField(name = "openid")
	private String openid;
}
