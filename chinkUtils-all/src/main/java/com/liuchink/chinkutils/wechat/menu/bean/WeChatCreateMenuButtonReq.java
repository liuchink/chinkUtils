package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import lombok.Data;

import java.util.List;

/**
 * 一级菜单
 *
 * @author liuchink
 * @since 2018/1/3 10:47
 */
@Data
public class WeChatCreateMenuButtonReq {
	@JSONField(name = "sub_button")
	private List<WeChatCreateMenuSubButtonReq> subButton;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "key")
	private String key;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "appid")
	private String appId;
	@JSONField(name = "pagepath")
	private String pagePath;
	@JSONField(name = "article_id")
	private String articleId;


	public WeChatCreateMenuButtonReq() {
		this.subButton = Lists.newArrayList();
	}
}
