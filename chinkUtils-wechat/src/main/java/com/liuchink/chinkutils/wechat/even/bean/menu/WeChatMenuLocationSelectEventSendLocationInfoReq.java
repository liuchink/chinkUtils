package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出地理位置选择器的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuLocationSelectEventSendLocationInfoReq
		extends WeChatMenuBaseEventReq {
	private static final long serialVersionUID = -1729695463315493252L;
	@XStreamAlias("Location_X")
	private String locationx;
	@XStreamAlias("Location_Y")
	private String locationy;
	@XStreamAlias("Scale")
	private String scale;
	@XStreamAlias("Label")
	private String label;
	@XStreamAlias("Poiname")
	private String poiname;
}
