package com.liuchink.chinkutils.baidu.bean.suggestion;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;

/**
 * @author liugang
 * @since 2022/2/9 13:47
 */
@Data
public class PlaceSuggestionReq implements Serializable {
	private static final long serialVersionUID = -6988578128510166969L;
	@JSONField(name = "query")
	private String query;
	@JSONField(name = "region")
	private String region;
	@JSONField(name = "city_limit")
	private Boolean cityLimit;
	@JSONField(name = "location")
	private String location;
	@JSONField(name = "coord_type")
	private String coordType;
	@JSONField(name = "ret_coordtype")
	private String retCoordtype;
	@JSONField(name = "output")
	private String output;
	@JSONField(name = "ak")
	private String ak;
	@JSONField(name = "sn")
	private String sn;
	@JSONField(name = "timestamp")
	private String timestamp;

	public PlaceSuggestionReq() {
		this.output = "json";
	}
}
