package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 图片消息
 *
 * @author liugang
 * @since 2018/9/6 14:53
 */
@Data
public class WeChatPassivityImageMsg implements Serializable {

	private static final long serialVersionUID = 1431198654777091809L;
	@JSONField(name = "media_id")
	private String mediaId;
}
