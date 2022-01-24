package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 20:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class UpdateCouponResult extends WeChatCommonResult {
	private static final long serialVersionUID = 6624153601628219922L;
	@JSONField(name = "send_check")
	private Boolean sendCheck;
}
