package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 卡券基本信息-使用日期，有效期的信息
 *
 * @author liuchink
 * @since 2018/6/2516:03
 */
@Data
public class BaseInfoDateInfo  {

	@JSONField(name = "type")
	private String type;
	@JSONField(name = "begin_timestamp")
	private Integer beginTimestamp;
	@JSONField(name = "end_timestamp")
	private Integer endTimestamp;
	@JSONField(name = "fixed_term")
	private Integer fixedTerm;
	@JSONField(name = "fixed_begin_term")
	private Integer fixedBeginTerm;
}
