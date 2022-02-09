package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class GeocodingReq implements Serializable {
	private static final long serialVersionUID = 8396441469068905650L;
	private String address;
	private String city;
	@JSONField(name = "ret_coordtype")
	private String retCoordtype;
	private String ak;
	private String sn;
	private String output;
	private String callback;

	public GeocodingReq() {
		this.output = "json";
	}
}
