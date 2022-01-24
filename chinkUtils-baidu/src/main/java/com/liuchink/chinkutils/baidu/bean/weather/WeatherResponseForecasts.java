package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherResponseForecasts implements Serializable {
	private static final long serialVersionUID = -3328807997468770530L;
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
