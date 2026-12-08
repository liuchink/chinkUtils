package com.liuchink.chinkutils.wechat.security.bean;

import java.util.Date;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * ApiTicketResult
 *
 * @author liuchink
 * @since 2018/1/4 14:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatApiTicketResp extends WeChatCommonResp {
	@JSONField(name = "ticket")
	private String ticket;
	@JSONField(name = "expires_in")
	private Integer expiresIn;
	private Date addTime;
}
