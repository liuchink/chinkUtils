package com.liuchink.chinkutils.wechat.menu.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 个性化菜单
 *
 * @author liuchink
 * @since 2018/1/3 10:48
 */
@Data
public class WeChatCreateMenuMatchrule  {
	@JSONField(name = "tag_id")
	private String tagId;
	@JSONField(name = "sex")
	private String sex;
	@JSONField(name = "country")
	private String country;
	@JSONField(name = "province")
	private String province;
	@JSONField(name = "city")
	private String city;
	@JSONField(name = "client_platform_type")
	private String clientPlatformType;
	@JSONField(name = "language")
	private String language;
}
