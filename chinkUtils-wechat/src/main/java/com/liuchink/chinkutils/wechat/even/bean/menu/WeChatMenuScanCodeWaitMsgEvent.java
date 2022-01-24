package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 扫码推事件且弹出“消息接收中”提示框的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuScanCodeWaitMsgEvent extends WeChatMenuBaseEvent {
	private static final long serialVersionUID = 4368561195802275951L;

	public WeChatMenuScanCodeWaitMsgEvent() {
		this.weChatMenusEventScanCodeInfo = new WeChatMenusEventScanCodeInfo();
	}

	@XStreamAlias("ScanCodeInfo")
	private WeChatMenusEventScanCodeInfo weChatMenusEventScanCodeInfo;
}
