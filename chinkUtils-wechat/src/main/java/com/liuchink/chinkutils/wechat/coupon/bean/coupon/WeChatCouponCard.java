package com.liuchink.chinkutils.wechat.coupon.bean.coupon;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.type.*;
import com.liuchink.chinkutils.wechat.coupon.bean.member.create.MemberCard;

import lombok.Data;

/**
 * 卡券信息-card结构
 *
 * @author liugang
 * @since 2018/6/2516:17
 */
@Data
public class WeChatCouponCard implements Serializable {
	private static final long serialVersionUID = 4544513035325708021L;

	public WeChatCouponCard() {
		this.weChatCouponGroupon = new WeChatCouponGroupon();
		this.weChatCouponCash = new WeChatCouponCash();
		this.weChatCouponDiscount = new WeChatCouponDiscount();
		this.weChatCouponGift = new WeChatCouponGift();
		this.weChatCouponGeneral = new WeChatCouponGeneral();
		this.memberCard = new MemberCard();
	}

	/**
	 * 卡券类型-通用
	 */
	@JSONField(name = "card_type")
	private WeChatCouponCardType weChatCouponCardType;
	/**
	 * 团购券
	 */
	@JSONField(name = "groupon")
	private WeChatCouponGroupon weChatCouponGroupon;
	/**
	 * 现金券
	 */
	@JSONField(name = "cash")
	private WeChatCouponCash weChatCouponCash;
	/**
	 * 折扣券
	 */
	@JSONField(name = "discount")
	private WeChatCouponDiscount weChatCouponDiscount;
	/**
	 * 兑换券
	 */
	@JSONField(name = "gift")
	private WeChatCouponGift weChatCouponGift;
	/**
	 * 优惠券
	 */
	@JSONField(name = "general_coupon")
	private WeChatCouponGeneral weChatCouponGeneral;
	/**
	 * 会员卡
	 */
	@JSONField(name = "member_card")
	private MemberCard memberCard;
}
