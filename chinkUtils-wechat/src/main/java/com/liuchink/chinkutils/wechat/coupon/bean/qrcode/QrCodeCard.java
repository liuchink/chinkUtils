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
public class QrCodeCard implements Serializable {
	private static final long serialVersionUID = -8157538937432136091L;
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
