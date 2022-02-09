package com.liuchink.chinkutils.baidu.bean.placesearch;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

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
public class PlaceSearchRadiusReq extends PlaceSearchBaseReq
		implements Serializable {
	private static final long serialVersionUID = -6967390338073707158L;
	@JSONField(name = "location")
	private String location;
	@JSONField(name = "radius")
	private String radius;
	@JSONField(name = "radius_limit")
	private String radiusLimit;
}
