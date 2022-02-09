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
public class PlaceSearchRegionReq extends PlaceSearchBaseReq
		implements Serializable {
	private static final long serialVersionUID = -6967390338073707158L;
	@JSONField(name = "region")
	private String region;
	@JSONField(name = "city_limit")
	private String cityLimit;
}
