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
	@JSONField(name = "phone_info")
	private GetUserPhoneNumberPhoneInfoResult getUserPhoneNumberPhoneInfoResult;
}
