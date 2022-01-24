package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liugang
 * @since 2018/6/29 10:08
 */
@Data
public class QrCodeActionInfo implements Serializable {
	private static final long serialVersionUID = 8223939715664340169L;

	public QrCodeActionInfo() {
		this.qrCodeCard = new QrCodeCard();
		this.qrCodeMultipleCard = new QrCodeMultipleCard();
	}

	@JSONField(name = "card")
	private QrCodeCard qrCodeCard;
	@JSONField(name = "multiple_card")
	private QrCodeMultipleCard qrCodeMultipleCard;
}
