package com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummary;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取接口分析数据
 *
 * @author liugang
 * @since 2018/5/3 10:01
 */
@Data
public class GetInterfaceSummaryResultList implements Serializable {
	private static final long serialVersionUID = 4463986899978643372L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "callback_count")
	private String callbackCount;
	@JSONField(name = "fail_count")
	private String failCount;
	@JSONField(name = "total_time_cost")
	private String totalTimeCost;
	@JSONField(name = "max_time_cost")
	private String maxTimeCost;

}
