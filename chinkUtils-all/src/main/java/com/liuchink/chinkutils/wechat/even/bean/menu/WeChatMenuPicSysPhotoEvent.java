package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出系统拍照发图的事件推送
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuPicSysPhotoEvent extends WeChatMenuBaseEvent {

	public WeChatMenuPicSysPhotoEvent() {
		this.sendPicsInfoReq = new WeChatMenusEventSendPicsInfo();
	}

	@XStreamAlias("SendPicsInfo")
	private WeChatMenusEventSendPicsInfo sendPicsInfoReq;
}
