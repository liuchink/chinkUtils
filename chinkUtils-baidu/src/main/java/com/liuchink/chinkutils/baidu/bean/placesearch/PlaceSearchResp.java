package com.liuchink.chinkutils.baidu.bean.placesearch;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class PlaceSearchResp<T> extends BaiDuMapResp implements Serializable {

	private static final long serialVersionUID = -7973049239617877364L;
	@JSONField(name = "result_type")
	private String resultType;
	private List<T> results;
	private String xmlResult;
}
