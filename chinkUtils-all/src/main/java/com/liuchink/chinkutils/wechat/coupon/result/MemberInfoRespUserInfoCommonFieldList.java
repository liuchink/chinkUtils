package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 *
 *
 * @author liuchink
 * @since 2018/1/4 13:09
 */
@Data
public class MemberInfoRespUserInfoCommonFieldList {
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "value")
	private String value;
}
