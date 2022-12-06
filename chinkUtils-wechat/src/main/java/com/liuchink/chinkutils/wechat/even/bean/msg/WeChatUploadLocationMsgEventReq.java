package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 上报地理位置消息事件解析实体
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatUploadLocationMsgEventReq extends WeChatMsgBaseEventReq {
	private static final long serialVersionUID = -2549878756934937721L;
	@XStreamAlias("Latitude")
	private String latitude;
	@XStreamAlias("Longitude")
	private String longitude;
	@XStreamAlias("Precision")
	private String precision;

}
