package com.liuchink.chinkutils.wechat.menu.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 个性化菜单
 *
 * @author liugang
 * @since 2018/1/3 10:48
 */
@Data
public class WeChatMenuMatchrule implements Serializable {
	private static final long serialVersionUID = 5612741862988997520L;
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
