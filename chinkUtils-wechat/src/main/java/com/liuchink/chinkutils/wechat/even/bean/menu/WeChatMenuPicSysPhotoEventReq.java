package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出系统拍照发图的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuPicSysPhotoEventReq extends WeChatMenuBaseEventReq {
	private static final long serialVersionUID = -6614131911878855645L;

	public WeChatMenuPicSysPhotoEventReq() {
		this.weChatMenusEventSendPicsInfoReq = new WeChatMenusEventSendPicsInfoReq();
	}

	@XStreamAlias("SendPicsInfo")
	private WeChatMenusEventSendPicsInfoReq weChatMenusEventSendPicsInfoReq;
}
