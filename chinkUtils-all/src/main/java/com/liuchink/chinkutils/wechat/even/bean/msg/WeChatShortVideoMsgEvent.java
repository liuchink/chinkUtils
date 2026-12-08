package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 小视频消息事件解析实体
 *
 * @author liuchink
 * @since 2019/4/24 22:32
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatShortVideoMsgEvent extends WeChatBaseEvent {
	@XStreamAlias("MediaId")
	private String mediaId;
	@XStreamAlias("ThumbMediaId")
	private String thumbMediaId;

}
