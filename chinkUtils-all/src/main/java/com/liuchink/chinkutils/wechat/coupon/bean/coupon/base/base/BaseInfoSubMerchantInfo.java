package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/7/23 16:35
 */
@Data
public class BaseInfoSubMerchantInfo  {
	@JSONField(name = "merchant_id")
	private String merchantId;
}
