package com.liuchink.chinkutils.wechat.even.bean.template;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 模板送消息解析实体
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatTemplateEvent extends WeChatBaseEvent {
	private static final long serialVersionUID = -6317107411703784563L;
	@XStreamAlias("Status")
	private String status;
}
