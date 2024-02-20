package com.liuchink.chinkutils.wechat.masssend.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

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
public class WeChatMassSpeedResult extends WeChatCommonResponse {
	@JSONField(name = "speed")
	private String speed;
	@JSONField(name = "realspeed")
	private String realSpeed;
}
