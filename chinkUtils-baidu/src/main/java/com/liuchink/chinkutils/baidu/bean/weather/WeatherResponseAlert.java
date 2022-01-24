package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherResponseAlert implements Serializable {
	private static final long serialVersionUID = 6354914536224940394L;
	private String type;
	private String level;
	private String title;
	private String desc;
}
