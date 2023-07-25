package com.liuchink.chinkutils.baidu.bean.weather;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespForecasts  {
	private String date;
	private String week;
	private String high;
	private String low;
	@JSONField(name = "wc_day")
	private String wcDay;
	@JSONField(name = "wc_night")
	private String wcNight;
	@JSONField(name = "wd_day")
	private String wdDay;
	@JSONField(name = "wd_night")
	private String wdNight;
	@JSONField(name = "text_day")
	private String textDay;
	@JSONField(name = "text_night")
	private String textNight;
}
