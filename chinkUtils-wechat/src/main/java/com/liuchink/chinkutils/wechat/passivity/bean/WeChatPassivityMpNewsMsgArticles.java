package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

import java.util.List;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liugang
 * @since 2018/9/6 15:00
 */
@Data
public class WeChatPassivityMpNewsMsgArticles {

	@XStreamAlias("item")
	private List<WeChatPassivityMpNewsMsgArticlesItem> item;
}
