package com.liuchink.chinkutils.wechat.coupon.result;


import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/6/26 13:28
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CouponImageResult extends WeChatCommonResult {
	private static final long serialVersionUID = 7797789984002565261L;
	private String url;
}
