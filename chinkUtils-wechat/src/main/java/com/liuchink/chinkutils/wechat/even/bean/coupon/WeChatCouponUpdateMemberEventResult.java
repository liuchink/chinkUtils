package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 会员卡更新
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponUpdateMemberEventResult extends WeChatBaseEventResult {
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("UserCardCode")
	private String userCardCode;
	@XStreamAlias("ModifyBonus")
	private Integer modifyBonus;
	@XStreamAlias("ModifyBalance")
	private Integer modifyBalance;
}
