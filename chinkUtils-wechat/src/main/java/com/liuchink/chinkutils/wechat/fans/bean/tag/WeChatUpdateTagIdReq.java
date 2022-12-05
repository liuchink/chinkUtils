package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/12/5 15:30
 */
@Data
public class WeChatUpdateTagIdReq {
	@JSONField(name = "id")
	private String id;
	@JSONField(name = "name")
	private String name;
}
