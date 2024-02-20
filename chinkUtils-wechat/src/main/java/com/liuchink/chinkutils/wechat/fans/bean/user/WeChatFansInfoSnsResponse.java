package com.liuchink.chinkutils.wechat.fans.bean.user;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/4 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatFansInfoSnsResponse extends WeChatCommonResponse {
	@JSONField(name = "openid")
	private Integer openid;
	@JSONField(name = "nickname")
	private String nickname;
	@JSONField(name = "sex")
	private String sex;
	@JSONField(name = "province")
	private Integer province;
	@JSONField(name = "city")
	private String city;
	@JSONField(name = "country")
	private String country;
	@JSONField(name = "headimgurl")
	private String headimgurl;
	@JSONField(name = "privilege")
	private String privilege;
	@JSONField(name = "unionid")
	private String unionid;
}
