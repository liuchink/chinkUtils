package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatRecordList extends WeChatCommonResult {
	private static final long serialVersionUID = 6793197216685837441L;

	public WeChatRecordList() {
		this.listWeChatRecord = Lists.newArrayList();
	}

	@JSONField(name = "recordlist")
	private List<WeChatRecord> listWeChatRecord;
	@JSONField(name = "number")
	private Integer number;
	@JSONField(name = "msgid")
	private Integer msgId;
}
