package com.liuchink.chinkutils.wechat.security.bean;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * ApiTicketResult
 *
 * @author liugang
 * @since 2018/1/4 14:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatApiTicketResult extends WeChatCommonResult {
	private static final long serialVersionUID = -5715262478851960259L;
	@JSONField(name = "ticket")
	private String ticket;
	@JSONField(name = "expires_in")
	private Integer expiresIn;
	private Date addTime;
}
