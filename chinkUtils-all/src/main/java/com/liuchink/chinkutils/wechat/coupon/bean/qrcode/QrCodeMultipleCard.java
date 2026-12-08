package com.liuchink.chinkutils.wechat.coupon.bean.qrcode;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 惠券领取二维码
 *
 * @author liuchink
 * @since 2018/6/29 10:08
 */
@Data
public class QrCodeMultipleCard {

	public QrCodeMultipleCard() {
		this.cardList = Lists.newArrayList();
	}

	@JSONField(name = "card_list")
	private List<QrCodeMultipleCardList> cardList;
}
