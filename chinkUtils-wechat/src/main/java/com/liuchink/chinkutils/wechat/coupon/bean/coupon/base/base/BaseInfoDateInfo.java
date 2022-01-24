package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 卡券基本信息-使用日期，有效期的信息
 *
 * @author liugang
 * @since 2018/6/2516:03
 */
@Data
public class BaseInfoDateInfo implements Serializable {
	private static final long serialVersionUID = 4874455181092546636L;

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
