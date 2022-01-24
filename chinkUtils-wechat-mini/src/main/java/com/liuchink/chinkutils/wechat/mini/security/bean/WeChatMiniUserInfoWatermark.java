package com.liuchink.chinkutils.wechat.mini.security.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 小程序用户信息加密
 *
 * @author liugang
 * @since 2018/7/19 13:28
 */
@Data
public class WeChatMiniUserInfoWatermark implements Serializable {
	private static final long serialVersionUID = 7687011947397196951L;
	@JSONField(name = "timestamp")
	private String timestamp;
	@JSONField(name = "appid")
	private String appId;
}
