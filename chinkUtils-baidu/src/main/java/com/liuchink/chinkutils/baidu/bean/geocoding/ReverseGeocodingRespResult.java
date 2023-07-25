package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapLocation;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingRespResult {

	public ReverseGeocodingRespResult() {
		this.location = new BaiDuMapLocation();
		this.addressComponent = Lists.newArrayList();
		this.pois = Lists.newArrayList();
		this.roads = Lists.newArrayList();
		this.poiRegions = Lists.newArrayList();

	}

	private BaiDuMapLocation location;
	@JSONField(name = "formatted_address")
	private String formattedAddress;
	@JSONField(name = "addressComponent")
	private List<ReverseGeocodingRespAddressComponent> addressComponent;
	@JSONField(name = "pois")
	private List<ReverseGeocodingRespPois> pois;
	@JSONField(name = "roads")
	private List<ReverseGeocodingRespRoads> roads;
	@JSONField(name = "poiRegions")
	private List<ReverseGeocodingRespPoiRegions> poiRegions;
	@JSONField(name = "sematic_description")
	private String sematicDescription;
	private String cityCode;
}
