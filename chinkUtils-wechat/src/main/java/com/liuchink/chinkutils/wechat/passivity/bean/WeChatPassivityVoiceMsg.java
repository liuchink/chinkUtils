package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 语音消息
 *
 * @author liugang
 * @since 2018/9/6 14:54
 */
@Data
public class WeChatPassivityVoiceMsg implements Serializable {

	private static final long serialVersionUID = 1788031958876914219L;
	@JSONField(name = "media_id")
	private String mediaId;
}
