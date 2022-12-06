package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 文本消息
 *
 * @author liugang
 * @since 2019/4/24 22:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatTextMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = -2752511476303074506L;
	@XStreamAlias("Content")
	private String content;
}
