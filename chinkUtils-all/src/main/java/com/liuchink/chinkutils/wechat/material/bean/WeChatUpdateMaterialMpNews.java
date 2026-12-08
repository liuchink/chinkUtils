package com.liuchink.chinkutils.wechat.material.bean;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/26 13:02
 */
@Data
public class WeChatUpdateMaterialMpNews {
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "index")
	private String index;
	@JSONField(name = "articles")
	List<WeChatUpdateMaterialMpNewsArticle> articles;

	public WeChatUpdateMaterialMpNews() {
		this.articles = Lists.newArrayList();
	}
}
