package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出微信相册发图器的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuPicWeiXinEventReq extends WeChatMenuBaseEventReq {
	private static final long serialVersionUID = 6125058793551518465L;

	public WeChatMenuPicWeiXinEventReq() {
		this.weChatMenusEventSendPicsInfoReq = new WeChatMenusEventSendPicsInfoReq();
	}

	@XStreamAlias("SendPicsInfo")
	private WeChatMenusEventSendPicsInfoReq weChatMenusEventSendPicsInfoReq;
}
