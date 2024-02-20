package com.liuchink.chinkutils.wechat.masssend.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/4 13:49
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMassResult extends WeChatCommonResponse {
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "msg_id")
	private Long msgId;
	@JSONField(name = "msg_data_id")
	private Long msgDataId;
	@JSONField(name = "msg_status")
	private String msgStatus;
}
