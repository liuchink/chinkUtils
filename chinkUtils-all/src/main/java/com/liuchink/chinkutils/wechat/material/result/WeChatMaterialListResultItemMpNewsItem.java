package com.liuchink.chinkutils.wechat.material.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/29 16:28
 */
@Data
public class WeChatMaterialListResultItemMpNewsItem  {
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
