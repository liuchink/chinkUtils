package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 卡券转增
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponPresentEventResult extends WeChatBaseEventResult {
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("UserCardCode")
	private String userCardCode;
	@XStreamAlias("IsReturnBack")
	private Integer isReturnBack;
	@XStreamAlias("FriendUserName")
	private String friendUserName;
	@XStreamAlias("IsChatRoom")
	private Integer isChatRoom;
}
