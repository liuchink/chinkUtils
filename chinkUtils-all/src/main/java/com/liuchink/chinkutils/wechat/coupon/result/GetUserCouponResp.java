package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2019/7/1 20:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserCouponResp extends WeChatCommonResp {

	public GetUserCouponResp() {
		this.cardList = Lists.newArrayList();
	}

	@JSONField(name = "card_list")
	private List<GetUserCouponRespCardList> cardList;
	@JSONField(name = "has_share_card")
	private Boolean hasShareCard;
}
