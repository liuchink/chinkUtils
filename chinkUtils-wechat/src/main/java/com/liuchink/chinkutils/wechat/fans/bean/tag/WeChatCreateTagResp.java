package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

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
public class WeChatCreateTagResp extends WeChatCommonResp {
	@JSONField(name = "tag")
	private WeChatCreateTagIdResp weChatCreateTagIdResp;

	public WeChatCreateTagResp() {
		this.weChatCreateTagIdResp = new WeChatCreateTagIdResp();
	}
}
