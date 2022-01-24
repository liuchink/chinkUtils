package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingResponseRoads implements Serializable {
	private static final long serialVersionUID = 7348999176354337307L;
	private String name;
	private String distance;
}
