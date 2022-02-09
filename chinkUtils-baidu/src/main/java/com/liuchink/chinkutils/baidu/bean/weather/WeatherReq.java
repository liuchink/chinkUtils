package com.liuchink.chinkutils.baidu.bean.weather;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class WeatherReq implements Serializable {
	private static final long serialVersionUID = 7006408338502868716L;

	@JSONField(name = "district_id")
	private String districtId;
	@JSONField(name = "location")
	private String location;
	@JSONField(name = "ak")
	private String ak;
	@JSONField(name = "data_type")
	private String dataType;
	@JSONField(name = "output")
	private String output;
	@JSONField(name = "coordtype")
	private String coordtype;

	public WeatherReq() {
		this.output = "json";
	}
}
