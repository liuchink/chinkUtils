package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 视频消息
 *
 * @author liugang
 * @since 2018/9/6 14:55
 */
@Data
public class WeChatPassivityVideoMsg  {

	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "thumb_media_id")
	private String thumbMediaId;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "description")
	private String description;
}
