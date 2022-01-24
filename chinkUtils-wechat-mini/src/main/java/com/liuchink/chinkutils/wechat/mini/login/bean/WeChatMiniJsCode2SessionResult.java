package com.liuchink.chinkutils.wechat.mini.login.bean;


import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatMiniJsCode2SessionResult extends WeChatCommonResult {
	private static final long serialVersionUID = -3231406519348189116L;
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "session_key")
	private String sessionKey;
	@JSONField(name = "unionid")
	private String unionid;
	private Date addTime;
}
