package com.liuchink.chinkutils.wechat.even.bean.base;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 微信事件解析基础实体，所有事件实体都继承此实体
 *
 * @author liugang
 * @since 2019/4/24 22:42
 */
@Data
public class WeChatBaseEvent implements Serializable {
	private static final long serialVersionUID = 3505574298787481699L;
	@XStreamAlias("ToUserName")
	private String toUserName;
	@XStreamAlias("FromUserName")
	private String fromUserName;
	@XStreamAlias("CreateTime")
	private String createTime;
	@XStreamAlias("MsgType")
	private String msgType;

}
