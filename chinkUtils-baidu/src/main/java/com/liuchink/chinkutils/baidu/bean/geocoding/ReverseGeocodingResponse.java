package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapLocation;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingResponse implements Serializable {
	private static final long serialVersionUID = -1062254437151599403L;

	public ReverseGeocodingResponse() {
		this.location = new BaiDuMapLocation();
		this.listReverseGeocodingResponseAddressComponent = Lists
				.newArrayList();
		this.listReverseGeocodingResponsePois = Lists.newArrayList();
		this.listReverseGeocodingResponseRoads = Lists.newArrayList();
		this.listReverseGeocodingResponsePoiRegions = Lists.newArrayList();

	}

	private BaiDuMapLocation location;
	@JSONField(name = "formatted_address")
	private String formattedAddress;
	@JSONField(name = "addressComponent")
	private List<ReverseGeocodingResponseAddressComponent> listReverseGeocodingResponseAddressComponent;
	@JSONField(name = "pois")
	private List<ReverseGeocodingResponsePois> listReverseGeocodingResponsePois;
	@JSONField(name = "roads")
	private List<ReverseGeocodingResponseRoads> listReverseGeocodingResponseRoads;
	@JSONField(name = "poiRegions")
	private List<ReverseGeocodingResponsePoiRegions> listReverseGeocodingResponsePoiRegions;
	@JSONField(name = "sematic_description")
	private String sematicDescription;
	private String cityCode;
}
