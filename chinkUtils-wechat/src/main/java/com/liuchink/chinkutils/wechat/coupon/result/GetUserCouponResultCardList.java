package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/1 20:27
 */
@Data
public class GetUserCouponResultCardList implements Serializable {
	@JSONField(name = "code")
	private String code;
	@JSONField(name = "card_id")
	private String cardId;
}
