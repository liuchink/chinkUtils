package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2019/6/29 22:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class ImportCodeResult extends WeChatCommonResponse {
	@JSONField(name = "succ_code")
	private String succCode;
	@JSONField(name = "duplicate_code")
	private String duplicateCode;
	@JSONField(name = "fail_code")
	private String failCode;
}
