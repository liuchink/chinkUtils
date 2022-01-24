package com.liuchink.chinkutils.wechat.material.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 14:22
 */
@Data
public class WeChatMaterialArticle implements Serializable {
	private static final long serialVersionUID = 565254330072519420L;
	@JSONField(name = "thumb_media_id")
	private String thumbMediaId;
	@JSONField(name = "author")
	private String author;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "content_source_url")
	private String contentSourceUrl;
	@JSONField(name = "content")
	private String content;
	@JSONField(name = "digest")
	private String digest;
	@JSONField(name = "show_cover_pic")
	private String showCoverPic;
	@JSONField(name = "need_open_comment")
	private String needOpenComment;
	@JSONField(name = "only_fans_can_comment")
	private String onlyFansCanComment;

}
