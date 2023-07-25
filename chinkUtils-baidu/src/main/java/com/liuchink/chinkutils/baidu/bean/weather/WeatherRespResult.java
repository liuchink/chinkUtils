package com.liuchink.chinkutils.baidu.bean.weather;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespResult {

	public WeatherRespResult() {
		this.location = Lists.newArrayList();
		this.now = Lists.newArrayList();
		this.alert = Lists.newArrayList();
		this.indexes = Lists.newArrayList();
		this.forecasts = Lists.newArrayList();
	}

	@JSONField(name = "location")
	private List<WeatherRespLocation> location;
	@JSONField(name = "now")
	private List<WeatherRespNow> now;
	@JSONField(name = "alert")
	private List<WeatherRespAlert> alert;
	@JSONField(name = "indexes")
	private List<WeatherRespIndexes> indexes;
	@JSONField(name = "forecasts")
	private List<WeatherRespForecasts> forecasts;
}
