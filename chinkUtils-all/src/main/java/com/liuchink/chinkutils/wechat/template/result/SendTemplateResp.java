package com.liuchink.chinkutils.wechat.template.result;


import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2019/4/10 13:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class SendTemplateResp extends WeChatCommonResp {
	private String msgId;
}
