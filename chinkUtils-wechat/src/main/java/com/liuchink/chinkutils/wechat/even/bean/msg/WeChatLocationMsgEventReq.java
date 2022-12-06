package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 地理位置消息事件解析实体
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatLocationMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = 1263585264994932720L;
	@XStreamAlias("Location_X")
	private String locationx;
	@XStreamAlias("Location_Y")
	private String locationy;
	@XStreamAlias("Scale")
	private String scale;
	@XStreamAlias("Label")
	private String label;

}
