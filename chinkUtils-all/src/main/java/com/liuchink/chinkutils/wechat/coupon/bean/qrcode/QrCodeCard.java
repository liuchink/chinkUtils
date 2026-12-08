package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liuchink
 * @since 2018/6/29 10:08
 */
@Data
public class QrCodeCard  {
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "code")
	private String code;
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "is_unique_code")
	private Boolean uniqueCode;
	@JSONField(name = "outer_str")
	private String outerStr;

}
