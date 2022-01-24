package com.liuchink.chinkutils.wechat.masssend.send;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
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
	private static final long serialVersionUID = -3619145390254707320L;

	public WeChatMassOpenIdMsg() {
		this.listOpenId = Lists.newArrayList();
	}

	@JSONField(name = "touser")
	private List<String> listOpenId;
}
