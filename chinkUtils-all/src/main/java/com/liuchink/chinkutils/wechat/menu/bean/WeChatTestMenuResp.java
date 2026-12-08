package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 *
 *
 * @author liuchink
 * @since 2018/1/3 10:47
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatTestMenuResp extends WeChatCommonResp {

	public WeChatTestMenuResp() {
		this.listWeChatTestMenuSubButtonResp = Lists.newArrayList();
	}

	@JSONField(name = "button")
	private List<WeChatTestMenuSubButtonResp> listWeChatTestMenuSubButtonResp;
}
