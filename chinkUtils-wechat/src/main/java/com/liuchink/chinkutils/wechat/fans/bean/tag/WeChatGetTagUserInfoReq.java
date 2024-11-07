package com.liuchink.chinkutils.wechat.fans.bean.tag;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 16:18
 */
@Data
@ToString(callSuper = true)
public class WeChatGetTagUserInfoReq {
	@JSONField(name = "tagid")
	private String tagid;
	@JSONField(name = "next_openid")
	private String nextOpenid;

	public WeChatGetTagUserInfoReq() {
		this.nextOpenid = "";
	}
}
