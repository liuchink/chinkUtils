package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 音乐消息
 *
 * @author liugang
 * @since 2018/9/6 14:56
 */
@Data
public class WeChatPassivityMusicMsg  {

	@JSONField(name = "title")
	private String title;
	@JSONField(name = "description")
	private String description;
	@JSONField(name = "musicurl")
	private String musicurl;
	@JSONField(name = "hqmusicurl")
	private String hqmusicurl;
	@JSONField(name = "thumb_media_id")
	private String thumbMediaId;
}
