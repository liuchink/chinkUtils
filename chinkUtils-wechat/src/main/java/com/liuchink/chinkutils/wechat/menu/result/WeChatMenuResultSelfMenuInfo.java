package com.liuchink.chinkutils.wechat.menu.result;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatMenuResultSelfMenuInfo implements Serializable {
	private static final long serialVersionUID = 226045367123837815L;

	public void weChatMenuResultSelfMenuInfo() {
		this.listWeChatMenuResultButton = Lists.newArrayList();
	}

	@JSONField(name = "button")
	private List<WeChatMenuResultButton> listWeChatMenuResultButton;
}
