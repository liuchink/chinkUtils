package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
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
public class WeChatCouponPresentEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = -6936859812001462640L;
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
