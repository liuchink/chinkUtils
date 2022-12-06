package com.liuchink.chinkutils.wechat.even.bean.menu;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 点击菜单拉取消息事件解析实体
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuClickEventReq extends WeChatMenuBaseEventReq {
	private static final long serialVersionUID = -9215683152106419727L;
}
