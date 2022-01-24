package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liugang
 * @since 2018/6/29 10:05
 */
@Data
public class QrCode implements Serializable {
	private static final long serialVersionUID = 6055253756404319728L;
	@JSONField(name = "action_name")
	private String actionName;
	@JSONField(name = "expire_seconds")
	private Integer expireSeconds;
	@JSONField(name = "action_info")
	private QrCodeActionInfo qrCodeActionInfo;

	public QrCode() {
		this.actionName = "QR_CARD";
	}
}
