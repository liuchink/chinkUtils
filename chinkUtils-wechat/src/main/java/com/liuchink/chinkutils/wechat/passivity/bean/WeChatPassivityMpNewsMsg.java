package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liugang
 * @since 2018/9/6 15:00
 */
@Data
public class WeChatPassivityMpNewsMsg  {

	@JSONField(name = "media_id")
	private String mediaId;
}
