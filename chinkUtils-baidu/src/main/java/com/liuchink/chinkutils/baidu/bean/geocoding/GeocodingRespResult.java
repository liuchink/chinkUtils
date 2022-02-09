package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import com.liuchink.chinkutils.baidu.bean.BaiDuMapLocation;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class GeocodingRespResult implements Serializable {
	private static final long serialVersionUID = 8396441469068905650L;
	private BaiDuMapLocation location;
	private String precise;
	private String confidence;
	private String comprehension;
	private String level;
}
