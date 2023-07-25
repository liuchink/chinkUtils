package com.liuchink.chinkutils.baidu.bean.geocoding;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingRespPoiRegions {
	@JSONField(name = "direction_desc")
	private String directionDesc;
	private String name;
	private String tag;
}
