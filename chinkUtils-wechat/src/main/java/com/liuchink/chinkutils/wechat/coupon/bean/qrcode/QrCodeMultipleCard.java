package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liugang
 * @since 2018/6/29 10:08
 */
@Data
public class QrCodeMultipleCard implements Serializable {

	private static final long serialVersionUID = -6038179054392248452L;

	public QrCodeMultipleCard() {
		this.listQrCodeMultipleCardList = Lists.newArrayList();
	}

	@JSONField(name = "card_list")
	private List<QrCodeMultipleCardList> listQrCodeMultipleCardList;
}
