package com.liuchink.chinkutils.wechat.material.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/29 16:28
 */
@Data
public class WeChatMaterialListResultItemMpNewsItem implements Serializable {
	private static final long serialVersionUID = -1162721997149941448L;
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
