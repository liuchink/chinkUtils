package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信买单
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponPayCellEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = 7712766842727735405L;
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("UserCardCode")
	private String userCardCode;
	@XStreamAlias("TransId")
	private String transId;
	@XStreamAlias("LocationId")
	private Integer locationId;
	@XStreamAlias("Fee")
	private String fee;
	@XStreamAlias("OriginalFee")
	private String originalFee;
}
