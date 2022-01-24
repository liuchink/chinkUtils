package com.liuchink.chinkutils.wechat.even.bean.menu;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 扫码推事件的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventSendPicsInfo implements Serializable {
	private static final long serialVersionUID = -9139698161024771941L;

	public WeChatMenusEventSendPicsInfo() {
		this.weChatMenusEventSendPicsInfoPicList = new WeChatMenusEventSendPicsInfoPicList();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("PicList")
	private WeChatMenusEventSendPicsInfoPicList weChatMenusEventSendPicsInfoPicList;
}
