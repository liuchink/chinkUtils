package com.liuchink.chinkutils.wechat.menu.bean;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2018/1/3 10:47
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatTestMenu extends WeChatCommonResponse {

	public WeChatTestMenu() {
		this.button = Lists.newArrayList();
	}

	@JSONField(name = "button")
	private List<WeChatMenuButton> button;
}
