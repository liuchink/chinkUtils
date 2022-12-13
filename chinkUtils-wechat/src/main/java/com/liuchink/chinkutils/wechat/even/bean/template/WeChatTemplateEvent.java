package com.liuchink.chinkutils.wechat.even.bean.template;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;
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
public class WeChatTemplateEvent extends WeChatBaseEventResult {
	@XStreamAlias("Status")
	private String status;
}
