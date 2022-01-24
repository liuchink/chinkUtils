package com.liuchink.chinkutils.wechat.template.result;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/4/10 13:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class SendTemplateResult extends WeChatCommonResult {
	private static final long serialVersionUID = 8323313699876884321L;
	private String msgId;
}
