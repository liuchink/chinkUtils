package com.liuchink.chinkutils.baidu.bean.placesearch;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2022/2/8 13:25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class PlaceSearchRegionReq extends PlaceSearchBaseReq {
	@JSONField(name = "region")
	private String region;
	@JSONField(name = "city_limit")
	private String cityLimit;
}
