package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class ImportCodeResult extends WeChatCommonResult {
	private static final long serialVersionUID = 1419022247551895301L;
	@JSONField(name = "succ_code")
	private String succCode;
	@JSONField(name = "duplicate_code")
	private String duplicateCode;
	@JSONField(name = "fail_code")
	private String failCode;
}
