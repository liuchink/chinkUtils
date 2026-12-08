package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 图片消息
 *
 * @author liuchink
 * @since 2018/9/6 14:53
 */
@Data
public class WeChatPassivityImageMsgImage {

	@XStreamAlias("MediaId")
	private String mediaId;
}
