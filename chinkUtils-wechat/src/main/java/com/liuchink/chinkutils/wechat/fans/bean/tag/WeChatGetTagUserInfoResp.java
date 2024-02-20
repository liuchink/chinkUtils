package com.liuchink.chinkutils.wechat.fans.bean.tag;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 16:18
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatGetTagUserInfoResp extends WeChatCommonResponse {
	@JSONField(name = "count")
	private Integer count;
	@JSONField(name = "data")
	private WeChatGetTagUserInfoDataResp weChatGetTagUserInfoDataResp;
	@JSONField(name = "next_openid")
	private String nextOpenid;

	public WeChatGetTagUserInfoResp() {
		this.nextOpenid = "";
	}
}
