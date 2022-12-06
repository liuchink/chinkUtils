package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 点击菜单跳转链接时的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuViewEvent extends WeChatMenuBaseEventReq {

	private static final long serialVersionUID = 8317316988925271794L;
	@XStreamAlias("MenuId")
	private String menuId;
}
