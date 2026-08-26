package com.liuchink.chinkutils.wechat.masssend.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 13:51
 */
@Data
public class WeChatSubscribeMiniprogramReq {
	@JSONField(name = "appid")
	private String appid;
	@JSONField(name = "pagepath")
	private String pagepath;
}
