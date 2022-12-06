package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 卡券获取
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponGetEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = -3703478893156456907L;
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("IsGiveByFriend")
	private Integer isGiveByFriend;
	@XStreamAlias("UserCardCode")
	private String userCardCode;
	@XStreamAlias("FriendUserName")
	private String friendUserName;
	@XStreamAlias("OuterId")
	private Integer outerId;
	@XStreamAlias("OldUserCardCode")
	private String oldUserCardCode;
	@XStreamAlias("OuterStr")
	private String outerStr;
	@XStreamAlias("IsRestoreMemberCard")
	private Integer isRestoreMemberCard;
	@XStreamAlias("IsRecommendByFriend")
	private Integer isRecommendByFriend;
	@XStreamAlias("UnionId")
	private String unionId;
}
