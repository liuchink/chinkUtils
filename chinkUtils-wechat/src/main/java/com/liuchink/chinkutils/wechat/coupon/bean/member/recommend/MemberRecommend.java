package com.liuchink.chinkutils.wechat.coupon.bean.member.recommend;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since  2019/7/2 10:16
 */
@Data
public class MemberRecommend  {
	@JSONField(name = "card_id")
	private String cardid;
	@JSONField(name = "member_card")
	private MemberRecommendMemberCard memberRecommendMemberCard;
}
