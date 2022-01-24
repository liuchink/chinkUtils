package com.liuchink.chinkutils.wechat.material.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/26 13:02
 */
@Data
public class WeChatUpdateMaterialMpNewsArticle implements Serializable {
	private static final long serialVersionUID = 958165716860219884L;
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
}
