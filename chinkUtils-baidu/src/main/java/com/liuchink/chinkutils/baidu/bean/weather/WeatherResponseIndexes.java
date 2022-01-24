package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherResponseIndexes implements Serializable {
	private static final long serialVersionUID = -733605188105690598L;
	private String name;
	private String brief;
	private String detail;
}
