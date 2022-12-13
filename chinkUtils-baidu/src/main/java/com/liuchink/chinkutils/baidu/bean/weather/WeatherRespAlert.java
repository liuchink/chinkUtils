package com.liuchink.chinkutils.baidu.bean.weather;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherRespAlert  {
	private String type;
	private String level;
	private String title;
	private String desc;
}
