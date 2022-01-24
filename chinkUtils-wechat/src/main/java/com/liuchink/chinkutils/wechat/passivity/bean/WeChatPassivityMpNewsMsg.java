package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liugang
 * @since 2018/9/6 15:00
 */
@Data
public class WeChatPassivityMpNewsMsg implements Serializable {

	private static final long serialVersionUID = -7969003001423755077L;
	@JSONField(name = "media_id")
	private String mediaId;
}
