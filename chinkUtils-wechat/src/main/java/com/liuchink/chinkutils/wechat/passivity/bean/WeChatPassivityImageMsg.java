package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 图片消息
 *
 * @author liugang
 * @since 2018/9/6 14:53
 */
@Data
public class WeChatPassivityImageMsg  {

	@JSONField(name = "media_id")
	private String mediaId;
}
