package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2018/1/4 13:09
 */
@Data
public class MemberInfoResultUserInfoCommonFieldList implements Serializable {
	private static final long serialVersionUID = 5813591552164162829L;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "value")
	private String value;
}
