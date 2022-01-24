package com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummaryhour;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取接口分析分时数据
 *
 * @author liugang
 * @since 2018/5/3 10:01
 */
@Data
public class GetInterfaceSummaryHourResultList implements Serializable {
	private static final long serialVersionUID = 3548152982954863435L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "ref_hour")
	private String refHour;
	@JSONField(name = "callback_count")
	private String callbackCount;
	@JSONField(name = "fail_count")
	private String failCount;
	@JSONField(name = "total_time_cost")
	private String totalTimeCost;
	@JSONField(name = "max_time_cost")
	private String maxTimeCost;

}
