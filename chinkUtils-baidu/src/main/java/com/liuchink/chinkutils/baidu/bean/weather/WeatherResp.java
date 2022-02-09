package com.liuchink.chinkutils.baidu.bean.weather;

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
public class WeatherResp<T> extends BaiDuMapResp implements Serializable {

	private static final long serialVersionUID = -4154200748149828155L;
	private List<T> result;
	private String xmlResult;
}
