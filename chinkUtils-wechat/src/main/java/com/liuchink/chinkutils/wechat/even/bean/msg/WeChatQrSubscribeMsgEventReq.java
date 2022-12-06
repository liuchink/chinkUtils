package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 扫码关注公众号消息事件解析实体
 *
 * @author liugang
 * @since 2019/4/24 22:35
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatQrSubscribeMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = -8201141632405834040L;

	@XStreamAlias("EventKey")
	private String eventKey;
	@XStreamAlias("Ticket")
	private String ticket;
}
