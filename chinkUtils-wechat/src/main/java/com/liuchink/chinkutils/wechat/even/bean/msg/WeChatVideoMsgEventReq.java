package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 视频消息事件解析实体
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatVideoMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = 8164100052770673717L;
	@XStreamAlias("MediaId")
	private String mediaId;
	@XStreamAlias("ThumbMediaId")
	private String thumbMediaId;

}
