package com.liuchink.chinkutils.wechat.menu.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuButton;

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
public class WeChatTestMenuResult extends WeChatCommonResult {
	private static final long serialVersionUID = 7006677955391942471L;

	public WeChatTestMenuResult() {
		this.listWeChatMenuButton = Lists.newArrayList();
	}

	@JSONField(name = "button")
	private List<WeChatMenuButton> listWeChatMenuButton;
}
