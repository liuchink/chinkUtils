package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/18 16:49
 */
@Data
public class ActivateMemberServiceStatement implements Serializable {
	private static final long serialVersionUID = 3381588998503752264L;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "url")
	private String url;
}
