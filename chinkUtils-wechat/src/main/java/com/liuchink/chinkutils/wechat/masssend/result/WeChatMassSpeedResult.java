package com.liuchink.chinkutils.wechat.masssend.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatMassSpeedResult extends WeChatCommonResult {
	private static final long serialVersionUID = -5324542818948228451L;
	@JSONField(name = "speed")
	private String speed;
	@JSONField(name = "realspeed")
	private String realSpeed;
}
