package com.liuchink.chinkutils.wechat.fans.bean.tag;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 15:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCreateTagResult extends WeChatCommonResponse {
	@JSONField(name = "tag")
	private WeChatCreateTagIdResult tag;

	public WeChatCreateTagResult() {
		this.tag = new WeChatCreateTagIdResult();
	}
}
