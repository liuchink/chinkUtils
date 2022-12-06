package com.liuchink.chinkutils.wechat.menu.bean;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatMenuSelfMenuInfoResp  {
	private static final long serialVersionUID = 226045367123837815L;

	public void WeChatMenuSelfMenuInfoResp() {
		this.listWeChatMenuResultButton = Lists.newArrayList();
	}

	@JSONField(name = "button")
	private List<WeChatMenuButtonResp> listWeChatMenuResultButton;
}
