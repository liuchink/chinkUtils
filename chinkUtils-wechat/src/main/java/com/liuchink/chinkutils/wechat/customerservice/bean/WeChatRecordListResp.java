package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 服务聊天记录
 *
 * @author liugang
 * @since 2018/6/2713:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatRecordListResp extends WeChatCommonResp {

	public WeChatRecordListResp() {
		this.recordList = Lists.newArrayList();
	}

	@JSONField(name = "recordlist")
	private List<WeChatRecord> recordList;
	@JSONField(name = "number")
	private Integer number;
	@JSONField(name = "msgid")
	private Integer msgId;
}
