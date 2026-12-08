package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 图文消息（点击跳转到图文消息页面）
 *
 * @author liuchink
 * @since 2018/9/6 15:00
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityMpNewsMsg extends WeChatPassivityBaseMsg {

	public WeChatPassivityMpNewsMsg() {
		this.setMsgType("news");
	}

	@XStreamAlias("ArticleCount")
	private Integer aarticleCount;
	@XStreamAlias("Articles")
	private WeChatPassivityMpNewsMsgArticles articles;
}
