package com.liuchink.chinkutils.wechat.mini.login.bean;


import java.util.Date;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * JsCode2SessionResult
 *
 * @author liugang
 * @since 2018/1/4 14:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniJsCode2SessionResp extends WeChatCommonResp {
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "session_key")
	private String sessionKey;
	@JSONField(name = "unionid")
	private String unionid;
	private Date addTime;
}
