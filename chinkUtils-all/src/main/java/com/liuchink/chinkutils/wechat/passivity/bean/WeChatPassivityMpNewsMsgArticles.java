package com.liuchink.chinkutils.wechat.passivity.bean;

import java.util.List;

import com.google.common.collect.Lists;
import com.thoughtworks.xstream.annotations.XStreamImplicit;

import lombok.Data;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liuchink
 * @since 2018/9/6 15:00
 */
@Data
public class WeChatPassivityMpNewsMsgArticles {

	public WeChatPassivityMpNewsMsgArticles() {
		this.item = Lists.newArrayList();
	}

	@XStreamImplicit(itemFieldName = "item")
	private List<WeChatPassivityMpNewsMsgArticlesItem> item;
}
