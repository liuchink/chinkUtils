package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;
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
public class WeChatCouponPayCellEventResult extends WeChatBaseEventResult {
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
