package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class MemberResult extends WeChatCommonResult {
	private static final long serialVersionUID = 177783568318730379L;
	@JSONField(name = "card_id")
	private String cardId;
}
