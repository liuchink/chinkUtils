package com.liuchink.chinkutils.baidu.bean.placesearch;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@Data
public class PlaceSearchResponseDetailInfo implements Serializable {
	private static final long serialVersionUID = 4086832737419185096L;
	private String distance;
	private String type;
	private String tag;
	@JSONField(name = "navi_location")
	private String naviLocation;
	private String lng;
	private String lat;
	private String alias;
	@JSONField(name = "detail_url")
	private String detailUrl;
	private String price;
	@JSONField(name = "shop_hours")
	private String shopHours;
	@JSONField(name = "taste_rating")
	private String tasteRating;
	@JSONField(name = "service_rating")
	private String serviceRating;
	@JSONField(name = "environment_rating")
	private String environmentRating;
	@JSONField(name = "facility_rating")
	private String facilityRating;
	@JSONField(name = "hygiene_rating")
	private String hygieneRating;
	@JSONField(name = "technology_rating")
	private String technologyRating;
	@JSONField(name = "image_num")
	private String imageNum;
	@JSONField(name = "groupon_num")
	private String grouponNum;
	@JSONField(name = "discount_num")
	private String discountNum;
	@JSONField(name = "comment_num")
	private String commentNum;
	@JSONField(name = "favorite_num")
	private String favoriteNum;
	@JSONField(name = "checkin_num")
	private String checkinNum;
	private String brand;
	@JSONField(name = "content_tag")
	private String contentTag;

}
