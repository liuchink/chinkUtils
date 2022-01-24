package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 卡券高级信息-使用时段限制
 *
 * @author liugang
 * @since 2018/7/17 9:30
 */
@Data
public class AdvancedInfoTimeLimit implements Serializable {
	private static final long serialVersionUID = -5169952598908967393L;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "begin_hour")
	private Integer beginHour;
	@JSONField(name = "end_hour")
	private Integer endHour;
	@JSONField(name = "begin_minute")
	private Integer beginMinute;
	@JSONField(name = "end_minute")
	private Integer endMinute;
}
