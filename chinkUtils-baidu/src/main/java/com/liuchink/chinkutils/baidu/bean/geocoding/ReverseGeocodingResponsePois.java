package com.liuchink.chinkutils.baidu.bean.geocoding;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 15:41
 */
@Data
public class ReverseGeocodingResponsePois implements Serializable {
	private static final long serialVersionUID = 3526240964294502922L;
	private String addr;
	private String cp;
	private String direction;
	private String distance;
	private String name;
	private String tag;
	private String point;
	private String tel;
	private String uid;
	private String zip;
	@JSONField(name = "parent_poi")
	private String parentPoi;
}
