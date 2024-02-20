package com.liuchink.chinkutils.wechat.mini.security.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 小程序用户信息加密
 *
 * @author liugang
 * @since 2018/7/19 13:28
 */
@Data
public class WeChatMiniUserInfoWatermarkResponse  {
	@JSONField(name = "timestamp")
	private String timestamp;
	@JSONField(name = "appid")
	private String appId;
}
