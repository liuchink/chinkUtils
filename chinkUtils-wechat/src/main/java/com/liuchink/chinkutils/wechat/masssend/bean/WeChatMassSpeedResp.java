package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 14:32
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMassSpeedResp extends WeChatCommonResp {
	private static final long serialVersionUID = -5324542818948228451L;
	@JSONField(name = "speed")
	private String speed;
	@JSONField(name = "realspeed")
	private String realSpeed;
}
