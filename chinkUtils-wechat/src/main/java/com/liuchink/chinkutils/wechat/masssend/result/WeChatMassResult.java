package com.liuchink.chinkutils.wechat.masssend.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatMassResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4630943921201369388L;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "msg_id")
	private Long msgId;
	@JSONField(name = "msg_data_id")
	private Long msgDataId;
	@JSONField(name = "msg_status")
	private String msgStatus;
}
