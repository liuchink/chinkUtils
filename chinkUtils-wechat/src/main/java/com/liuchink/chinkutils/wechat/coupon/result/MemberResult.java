package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信会员返回结果
 *
 * @author liugang
 * @since 2018/1/4 13:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MemberResult extends WeChatCommonResponse {
	@JSONField(name = "card_id")
	private String cardId;
}
