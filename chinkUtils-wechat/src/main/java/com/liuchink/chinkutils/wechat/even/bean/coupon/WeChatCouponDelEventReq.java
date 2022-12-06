package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 卡券核销
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponDelEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = -6080047811382005982L;
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("UserCardCode")
	private String userCardCode;
}
