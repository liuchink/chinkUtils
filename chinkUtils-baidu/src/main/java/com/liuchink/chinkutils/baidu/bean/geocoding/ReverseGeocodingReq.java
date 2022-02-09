package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingReq implements Serializable {
	private static final long serialVersionUID = -1062254437151599403L;

	private String location;
	private String coordtype;
	@JSONField(name = "ret_coordtype")
	private String retCoordtype;
	private String radius;
	private String ak;
	private String sn;
	private String output;
	private String callback;
	@JSONField(name = "poi_types")
	private String poiTypes;
	@JSONField(name = "extensions_poi")
	private String extensionsPoi;
	@JSONField(name = "extensions_road")
	private String extensionsRoad;
	@JSONField(name = "extensions_town")
	private String extensionsTown;
	private String language;
	@JSONField(name = "language_auto")
	private String languageAuto;

	public ReverseGeocodingReq() {
		this.output = "json";
	}
}
