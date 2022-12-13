package com.liuchink.chinkutils.baidu.bean.weather;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespLocation  {
	private String country;
	private String province;
	private String city;
	private String name;
	private String id;
}
