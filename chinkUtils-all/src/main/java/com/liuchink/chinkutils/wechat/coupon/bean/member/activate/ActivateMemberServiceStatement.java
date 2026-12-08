package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/7/18 16:49
 */
@Data
public class ActivateMemberServiceStatement  {

	@JSONField(name = "name")
	private String name;
	@JSONField(name = "url")
	private String url;
}
