package com.liuchink.chinkutils.wechat.fans.bean.user;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
@ToString(callSuper = true)
public class WeChatFansBatchGetUserList {
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "lang")
	private String lang;
}
