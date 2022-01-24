package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class GetUserCouponResult extends WeChatCommonResult {
	private static final long serialVersionUID = -1441479860758927513L;

	public GetUserCouponResult() {
		this.listGetUserCouponResultCardList = Lists.newArrayList();
	}

	@JSONField(name = "card_list")
	private List<GetUserCouponResultCardList> listGetUserCouponResultCardList;
	@JSONField(name = "has_share_card")
	private Boolean hasShareCard;
}
