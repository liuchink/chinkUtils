package com.liuchink.chinkutils.wechat.material.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2019/4/25 17:05
 */
@Data
public class WeChatMaterialMediaFileItem implements Serializable {
	private static final long serialVersionUID = 6026610751143197306L;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "thumb_media_id")
	private String thumbMediaId;
	@JSONField(name = "show_cover_pic")
	private String showCoverPic;
	@JSONField(name = "author")
	private String author;
	@JSONField(name = "digest")
	private String digest;
	@JSONField(name = "content")
	private String content;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "content_source_url")
	private String contentSourceUrl;
}
