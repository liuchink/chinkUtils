package com.liuchink.chinkutils.wechat.template.result;


import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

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
public class SendTemplateResult extends WeChatCommonResponse {
	private String msgId;
}
