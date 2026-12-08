package com.liuchink.chinkutils.wechat.even.bean.menu;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 点击菜单拉取消息事件解析实体
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuClickEvent extends WeChatMenuBaseEvent {
}
