package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出拍照或者相册发图的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuPicPhotoOrAlbumEvent extends WeChatMenuBaseEvent {
	private static final long serialVersionUID = 5553061501649336515L;

	public WeChatMenuPicPhotoOrAlbumEvent() {
		this.weChatMenusEventSendPicsInfo = new WeChatMenusEventSendPicsInfo();
	}

	@XStreamAlias("SendPicsInfo")
	private WeChatMenusEventSendPicsInfo weChatMenusEventSendPicsInfo;
}
