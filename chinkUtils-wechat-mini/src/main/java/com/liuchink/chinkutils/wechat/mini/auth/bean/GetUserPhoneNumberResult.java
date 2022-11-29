package com.liuchink.chinkutils.wechat.mini.auth.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2021/12/28 10:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserPhoneNumberResult extends WeChatCommonResult {
	@JSONField(name = "phoneNumber")
	private String phoneNumber;
	@JSONField(name = "purePhoneNumber")
	private String purePhoneNumber;
	@JSONField(name = "countryCode")
	private String countryCode;
	@JSONField(name = "getUserPhoneNumberWatermarkResult")
	private GetUserPhoneNumberWatermarkResult getUserPhoneNumberWatermarkResult;
}
