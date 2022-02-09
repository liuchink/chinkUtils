package com.liuchink.chinkutils.baidu.bean.placesearch;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;

/**
 * @author liugang
 * @since 2022/2/8 13:25
 */
@Data
public class PlaceSearchBaseReq implements Serializable {
	private static final long serialVersionUID = 4421593310747933339L;
	@JSONField(name = "query")
	private String query;
	@JSONField(name = "tag")
	private String tag;
	@JSONField(name = "extensions_adcode")
	private String extensionsAdcode;
	@JSONField(name = "output")
	private String output;
	@JSONField(name = "scope")
	private String scope;
	@JSONField(name = "filter")
	private String filter;
	@JSONField(name = "coord_type")
	private String coordType;
	@JSONField(name = "ret_coordtype")
	private String retCoordtype;
	@JSONField(name = "page_size")
	private String pageSize;
	@JSONField(name = "page_num")
	private String pageNum;
	@JSONField(name = "ak")
	private String ak;
	@JSONField(name = "sn")
	private String sn;
	@JSONField(name = "timestamp")
	private String timestamp;
	@JSONField(name = "photo_show")
	private String photoShow;

	public PlaceSearchBaseReq() {
		this.output = "json";
	}
}
