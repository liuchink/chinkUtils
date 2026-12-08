package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 图片消息事件解析实体
 *
 * @author liuchink
 * @since 2019/4/24 22:25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatImageMsgEvent extends WeChatBaseEvent {
	@XStreamAlias("MediaId")
	private String mediaId;
	@XStreamAlias("PicUrl")
	private String picUrl;
}
