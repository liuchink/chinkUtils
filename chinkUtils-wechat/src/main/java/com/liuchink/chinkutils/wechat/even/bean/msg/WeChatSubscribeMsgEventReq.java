package com.liuchink.chinkutils.wechat.even.bean.msg;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 关注/取消关注事件
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatSubscribeMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = 199689283959812382L;
}
