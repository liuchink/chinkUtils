package com.liuchink.chinkutils.wechat.mini.user.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author liugang
 * @since 2021/12/28 10:59
 */
@Data
@ToString(callSuper = true)
public class WeChatMiniGetUserPhoneNumberWatermarkResult {
	@JSONField(name = "timestamp")
	private String timestamp;
	@JSONField(name = "appid")
	private String appid;
}
