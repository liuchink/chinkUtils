package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liugang
 * @since 2019/6/29 13:35
 */
@Data
public class QrCodeMultipleCardList implements Serializable {
	private static final long serialVersionUID = -1081509036044320116L;
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "code")
	private String code;
	@JSONField(name = "outer_str")
	private String outerStr;
}
