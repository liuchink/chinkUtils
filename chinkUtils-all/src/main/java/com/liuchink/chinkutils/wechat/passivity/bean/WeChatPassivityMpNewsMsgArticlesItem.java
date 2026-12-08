package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liuchink
 * @since 2018/9/6 15:00
 */
@Data
public class WeChatPassivityMpNewsMsgArticlesItem {

	@XStreamAlias("Title")
	private String title;
	@XStreamAlias("Description")
	private String description;
	@XStreamAlias("PicUrl")
	private String picUrl;
	@XStreamAlias("Url")
	private String url;
}
