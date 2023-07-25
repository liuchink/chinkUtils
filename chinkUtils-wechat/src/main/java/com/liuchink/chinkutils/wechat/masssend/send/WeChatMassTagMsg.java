package com.liuchink.chinkutils.wechat.masssend.send;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.masssend.bean.WeChatMassBase;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 根据标签群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMassTagMsg extends WeChatMassBase {

	public WeChatMassTagMsg() {
		this.filter = new WeChatMassTagMsgFilter();
	}

	@JSONField(name = "filter")
	private WeChatMassTagMsgFilter filter;
}
