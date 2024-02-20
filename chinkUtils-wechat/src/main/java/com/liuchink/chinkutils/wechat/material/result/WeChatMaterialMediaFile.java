package com.liuchink.chinkutils.wechat.material.result;

import java.io.InputStream;
import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 素材文件
 *
 * @author liugang
 * @since 2019/4/25 17:05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialMediaFile extends WeChatCommonResponse {

	public WeChatMaterialMediaFile() {
		this.newsItem = Lists.newArrayList();
	}

	private String fileName;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "description")
	private String description;
	@JSONField(name = "video_url")
	private String videoUrl;
	@JSONField(name = "down_url")
	private String downUrl;
	private String fullName;
	private String suffix;
	private String contentLength;
	private String contentType;
	private InputStream fileStream;
	@JSONField(name = "news_item")
	private List<WeChatMaterialMediaFileItem> newsItem;
}
