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
public class QrCodeActionInfo {

	public QrCodeActionInfo() {
		this.qrCodeCard = new QrCodeCard();
		this.multipleCard = new QrCodeMultipleCard();
	}

	@JSONField(name = "card")
	private QrCodeCard qrCodeCard;
	@JSONField(name = "multiple_card")
	private QrCodeMultipleCard multipleCard;
}
