package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liuchink
 * @since 2018/6/29 10:05
 */
@Data
public class QrCode  {
	@JSONField(name = "action_name")
	private String actionName;
	@JSONField(name = "expire_seconds")
	private Integer expireSeconds;
	@JSONField(name = "action_info")
	private QrCodeActionInfo actionInfo;

	public QrCode() {
		this.actionName = "QR_CARD";
	}
}
