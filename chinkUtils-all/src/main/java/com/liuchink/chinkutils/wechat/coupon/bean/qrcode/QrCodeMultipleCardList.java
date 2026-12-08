package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liuchink
 * @since 2019/6/29 13:35
 */
@Data
public class QrCodeMultipleCardList  {
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "code")
	private String code;
	@JSONField(name = "outer_str")
	private String outerStr;
}
