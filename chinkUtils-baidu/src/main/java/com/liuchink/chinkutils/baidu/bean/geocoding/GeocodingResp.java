package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;
import java.util.List;

import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GeocodingResp<T> extends BaiDuMapResp implements Serializable {
	private static final long serialVersionUID = 5546278591738594171L;
	private List<T> result;
	private String xmlResult;
}
