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
public class WeChatMenuResultSubButton implements Serializable {
	private static final long serialVersionUID = 3442444204514441851L;

	public void weChatMenuResultSubButton() {
		this.listWeChatMenuResultSubButtonList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<WeChatMenuResultSubButtonList> listWeChatMenuResultSubButtonList;
}
