package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/23 16:35
 */
@Data
public class BaseInfoSubMerchantInfo implements Serializable {
	private static final long serialVersionUID = -3339468791213743216L;
	@JSONField(name = "merchant_id")
	private String merchantId;
}
