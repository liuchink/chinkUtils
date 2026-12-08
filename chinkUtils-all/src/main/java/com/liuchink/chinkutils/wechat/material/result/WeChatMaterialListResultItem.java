package com.liuchink.chinkutils.wechat.material.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/26 9:21
 */
@Data
public class WeChatMaterialListResultItem  {

	public WeChatMaterialListResultItem() {
		this.content = new WeChatMaterialListResultItemMpNews();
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
	private WeChatMaterialListResultItemMpNews content;
}
