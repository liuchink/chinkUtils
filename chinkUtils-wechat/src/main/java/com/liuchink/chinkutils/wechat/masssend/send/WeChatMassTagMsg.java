package com.liuchink.chinkutils.wechat.masssend.send;

import com.alibaba.fastjson.annotation.JSONField;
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
	private static final long serialVersionUID = -3312882025425569918L;

	public WeChatMassTagMsg() {
		this.weChatMassTagMsgFilter = new WeChatMassTagMsgFilter();
	}

	@JSONField(name = "filter")
	private WeChatMassTagMsgFilter weChatMassTagMsgFilter;
}
