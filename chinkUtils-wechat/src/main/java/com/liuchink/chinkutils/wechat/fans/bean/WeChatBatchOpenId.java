package com.liuchink.chinkutils.wechat.fans.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 *
 * @author liugang
 * @since 2018/1/4 13:21
 */
@Data
public class WeChatBatchOpenId implements Serializable {
	private static final long serialVersionUID = -5823522954441544757L;
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "lang")
	private String lang;

	public WeChatBatchOpenId() {
		this.lang = "zh_CN";
	}

}
