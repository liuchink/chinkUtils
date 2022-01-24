package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/17 19:55
 */
@Data
public class MemberCardCustomField implements Serializable {
	private static final long serialVersionUID = 3640472690871282218L;
	@JSONField(name = "name_type")
	private String nameType;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "app_brand_user_name")
	private String appBrandUserName;
	@JSONField(name = "app_brand_pass")
	private String appBrandPass;
}
