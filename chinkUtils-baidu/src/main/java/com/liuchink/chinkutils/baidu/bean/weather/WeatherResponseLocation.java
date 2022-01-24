package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherResponseLocation implements Serializable {
	private static final long serialVersionUID = -367119267325528279L;
	private String country;
	private String province;
	private String city;
	private String name;
	private String id;
}
