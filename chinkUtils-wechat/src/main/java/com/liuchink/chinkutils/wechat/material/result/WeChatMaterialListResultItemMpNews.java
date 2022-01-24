package com.liuchink.chinkutils.wechat.material.result;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/29 16:28
 */
@Data
public class WeChatMaterialListResultItemMpNews implements Serializable {
	private static final long serialVersionUID = 6380854595249388427L;

	public WeChatMaterialListResultItemMpNews() {
		this.listWeChatMaterialListResultItemMpNewsItem = Lists.newArrayList();
	}

	@JSONField(name = "news_item")
	private List<WeChatMaterialListResultItemMpNewsItem> listWeChatMaterialListResultItemMpNewsItem;
}
