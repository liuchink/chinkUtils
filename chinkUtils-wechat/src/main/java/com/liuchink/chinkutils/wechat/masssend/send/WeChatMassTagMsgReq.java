package com.liuchink.chinkutils.wechat.masssend.send;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.masssend.bean.WeChatMassBaseReq;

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
public class WeChatMassTagMsgReq extends WeChatMassBaseReq {
	private static final long serialVersionUID = -3312882025425569918L;

	public WeChatMassTagMsgReq() {
		this.weChatMassTagMsgFilterReq = new WeChatMassTagMsgFilterReq();
	}

	@JSONField(name = "filter")
	private WeChatMassTagMsgFilterReq weChatMassTagMsgFilterReq;
}
