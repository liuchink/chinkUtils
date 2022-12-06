package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 扫码推事件的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventSendPicsInfoReq  {
	private static final long serialVersionUID = -9139698161024771941L;

	public WeChatMenusEventSendPicsInfoReq() {
		this.weChatMenusEventSendPicsInfoPicListReq = new WeChatMenusEventSendPicsInfoPicListReq();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("PicList")
	private WeChatMenusEventSendPicsInfoPicListReq weChatMenusEventSendPicsInfoPicListReq;
}
