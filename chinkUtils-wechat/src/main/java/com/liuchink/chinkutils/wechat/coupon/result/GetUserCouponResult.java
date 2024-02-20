package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 20:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserCouponResult extends WeChatCommonResponse {

	public GetUserCouponResult() {
		this.cardList = Lists.newArrayList();
	}

	@JSONField(name = "card_list")
	private List<GetUserCouponResultCardList> cardList;
	@JSONField(name = "has_share_card")
	private Boolean hasShareCard;
}
