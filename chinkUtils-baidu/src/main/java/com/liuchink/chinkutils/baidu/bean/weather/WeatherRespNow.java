package com.liuchink.chinkutils.baidu.bean.weather;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespNow  {
	private String temp;
	@JSONField(name = "feels_like")
	private String feelsLike;
	private String rh;
	@JSONField(name = "wind_class")
	private String windClass;
	@JSONField(name = "wind_dir")
	private String windDir;
	private String text;
	@JSONField(name = "prec_1h")
	private String prec1h;
	private String clouds;
	private String vis;
	private String aqi;
	private String pm25;
	private String pm10;
	private String no2;
	private String so2;
	private String o3;
	private String co;
	private String uptime;
}
