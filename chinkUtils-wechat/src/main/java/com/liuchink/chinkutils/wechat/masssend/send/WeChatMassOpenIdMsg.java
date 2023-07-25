package com.liuchink.chinkutils.wechat.masssend.send;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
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
public class WeChatMassOpenIdMsg extends WeChatMassBase {

	public WeChatMassOpenIdMsg() {
		this.toUser = Lists.newArrayList();
	}

	@JSONField(name = "touser")
	private List<String> toUser;
}
