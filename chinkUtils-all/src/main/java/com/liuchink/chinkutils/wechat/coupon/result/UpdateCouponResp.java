package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2019/7/1 20:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class UpdateCouponResp extends WeChatCommonResp {
	@JSONField(name = "send_check")
	private Boolean sendCheck;
}
