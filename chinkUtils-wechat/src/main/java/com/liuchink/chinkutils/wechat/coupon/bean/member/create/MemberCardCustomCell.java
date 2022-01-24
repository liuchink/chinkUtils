package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/17 19:58
 */
@Data
public class MemberCardCustomCell implements Serializable {
	private static final long serialVersionUID = -3510229273354332724L;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "tips")
	private String tips;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "app_brand_user_name")
	private String appBrandUserName;
	@JSONField(name = "app_brand_pass")
	private String appBrandPass;
}
