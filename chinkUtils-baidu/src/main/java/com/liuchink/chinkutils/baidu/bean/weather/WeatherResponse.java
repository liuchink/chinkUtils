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
public class WeatherResponse implements Serializable {
	private static final long serialVersionUID = 7006408338502868716L;

	public WeatherResponse() {
		this.listWeatherResponseLocation = Lists.newArrayList();
		this.listWeatherResponseNow = Lists.newArrayList();
		this.listWeatherResponseAlert = Lists.newArrayList();
		this.listWeatherResponseIndexes = Lists.newArrayList();
		this.listWeatherResponseForecasts = Lists.newArrayList();
	}

	@JSONField(name = "location")
	private List<WeatherResponseLocation> listWeatherResponseLocation;
	@JSONField(name = "now")
	private List<WeatherResponseNow> listWeatherResponseNow;
	@JSONField(name = "alert")
	private List<WeatherResponseAlert> listWeatherResponseAlert;
	@JSONField(name = "indexes")
	private List<WeatherResponseIndexes> listWeatherResponseIndexes;
	@JSONField(name = "forecasts")
	private List<WeatherResponseForecasts> listWeatherResponseForecasts;
}
