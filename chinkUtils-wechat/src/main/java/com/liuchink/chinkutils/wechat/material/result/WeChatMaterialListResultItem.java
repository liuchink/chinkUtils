package com.liuchink.chinkutils.wechat.material.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/26 9:21
 */
@Data
public class WeChatMaterialListResultItem implements Serializable {
	private static final long serialVersionUID = -3029267045431725473L;

	public WeChatMaterialListResultItem() {
		this.weChatMaterialListResultItemMpNews = new WeChatMaterialListResultItemMpNews();
	}

	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "update_time")
	private String updateTime;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "content")
	private WeChatMaterialListResultItemMpNews weChatMaterialListResultItemMpNews;
}
