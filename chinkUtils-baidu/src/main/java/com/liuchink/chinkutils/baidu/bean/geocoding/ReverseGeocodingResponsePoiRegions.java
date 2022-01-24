package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingResponsePoiRegions implements Serializable {
	private static final long serialVersionUID = 1642748456200220986L;
	@JSONField(name = "direction_desc")
	private String directionDesc;
	private String name;
	private String tag;
}
