package com.liuchink.chinkutils.wechat.even.bean.user;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/6 13:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class UserLocationEven extends WeChatBaseEventResult {
	@XStreamAlias("Event")
	private String event;
	@XStreamAlias("Latitude")
	private String latitude;
	@XStreamAlias("Longitude")
	private String longitude;
	@XStreamAlias("Precision")
	private String precision;
}
