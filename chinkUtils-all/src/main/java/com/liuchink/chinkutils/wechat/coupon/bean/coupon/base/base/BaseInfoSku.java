package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 卡券基本信息-商品信息
 *
 * @author liuchink
 * @since 2018/6/2516:01
 */
@Data
public class BaseInfoSku  {
	public BaseInfoSku(int quantity) {
		this.quantity = quantity;
	}

	@JSONField(name = "quantity")
	private Integer quantity;

}
