package com.liuchink.chinkutils.wechat.material.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/29 16:28
 */
@Data
public class WeChatMaterialListResultItemMpNews {

	public WeChatMaterialListResultItemMpNews() {
		this.newsItem = Lists.newArrayList();
	}

	@JSONField(name = "news_item")
	private List<WeChatMaterialListResultItemMpNewsItem> newsItem;
}
