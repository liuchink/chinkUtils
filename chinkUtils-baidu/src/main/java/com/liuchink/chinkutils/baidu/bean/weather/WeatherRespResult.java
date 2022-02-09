package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespResult implements Serializable {
	private static final long serialVersionUID = 7006408338502868716L;

	public WeatherRespResult() {
		this.listWeatherRespLocation = Lists.newArrayList();
		this.listWeatherRespNow = Lists.newArrayList();
		this.listWeatherRespAlert = Lists.newArrayList();
		this.listWeatherRespIndexes = Lists.newArrayList();
		this.listWeatherRespForecasts = Lists.newArrayList();
	}

	@JSONField(name = "location")
	private List<WeatherRespLocation> listWeatherRespLocation;
	@JSONField(name = "now")
	private List<WeatherRespNow> listWeatherRespNow;
	@JSONField(name = "alert")
	private List<WeatherRespAlert> listWeatherRespAlert;
	@JSONField(name = "indexes")
	private List<WeatherRespIndexes> listWeatherRespIndexes;
	@JSONField(name = "forecasts")
	private List<WeatherRespForecasts> listWeatherRespForecasts;
}
