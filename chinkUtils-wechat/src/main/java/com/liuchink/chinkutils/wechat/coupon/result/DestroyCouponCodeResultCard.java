package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2019/6/29 22:48
 */
@Data
@ToString(callSuper = true)
public class DestroyCouponCodeResultCard implements Serializable {
	@JSONField(name = "card_id")
	private String cardId;
}
