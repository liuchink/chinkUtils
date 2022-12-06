package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 小视频消息事件解析实体
 *
 * @author liugang
 * @since 2019/4/24 22:32
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatShortVideoMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = -3249863077563353100L;
	@XStreamAlias("MediaId")
	private String mediaId;
	@XStreamAlias("ThumbMediaId")
	private String thumbMediaId;

}
