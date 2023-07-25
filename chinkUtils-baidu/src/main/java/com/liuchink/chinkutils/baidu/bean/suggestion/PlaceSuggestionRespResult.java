package com.liuchink.chinkutils.baidu.bean.suggestion;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapLocation;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@Data
public class PlaceSuggestionRespResult  {

	public PlaceSuggestionRespResult() {
		this.children = Lists.newArrayList();
	}

	private String total;
	private String name;
	private BaiDuMapLocation location;
	private String uid;
	private String province;
	private String city;
	private String cityid;
	private String district;
	private String adcode;
	private String business;
	private String tag;
	private String address;
	@JSONField(name = "children")
	private List<PlaceSuggestionRespChildren> children;
}
