package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 音乐消息
 *
 * @author liugang
 * @since 2018/9/6 14:56
 */
@Data
public class WeChatPassivityMusicMsg implements Serializable {

	private static final long serialVersionUID = 1071345456701719423L;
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
