package com.liuchink.chinkutils.wechat.menu.bean;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 一级菜单
 *
 * @author liugang
 * @since 2018/1/3 10:47
 */
@Data
public class WeChatMenuButton implements Serializable {
	private static final long serialVersionUID = -3015995378238936278L;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "key")
	private String key;
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "appid")
	private String appId;
	@JSONField(name = "pagepath")
	private String pagePath;
	@JSONField(name = "article_id")
	private String articleId;
	@JSONField(name = "sub_button")
	private List<WeChatMenuSubButton> listWeChatMenuSubButton;

	public WeChatMenuButton() {
		this.listWeChatMenuSubButton = Lists.newArrayList();
	}
}
