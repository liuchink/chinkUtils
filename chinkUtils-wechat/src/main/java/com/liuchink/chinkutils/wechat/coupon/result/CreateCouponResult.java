package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 创建卡券返回结果
 *
 * @author liugang
 * @since  2019/6/29 22:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CreateCouponResult extends WeChatCommonResult {
	private static final long serialVersionUID = 8183470660556420431L;
	/**
	 * 卡券ID
	 */
	@JSONField(name = "card_id")
	private String cardId;
}
