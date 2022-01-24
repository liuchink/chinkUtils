package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base.BaseInfoDateInfo;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base.BaseInfoSku;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.base.BaseInfoSubMerchantInfo;

import lombok.Data;

/**
 * 卡券基本信息
 *
 * @author liugang
 * @since 2018/6/2515:58
 */
@Data
public class WeChatCouponBaseInfo implements Serializable {
	private static final long serialVersionUID = -5141730859514500699L;

	public WeChatCouponBaseInfo() {
		this.baseInfoSubMerchantInfo = new BaseInfoSubMerchantInfo();
	}

	@JSONField(name = "sub_merchant_info")
	private BaseInfoSubMerchantInfo baseInfoSubMerchantInfo;
	@JSONField(name = "logo_url")
	private String logoUrl;
	@JSONField(name = "code_type")
	private String codeType;
	@JSONField(name = "brand_name")
	private String brandName;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "color")
	private String color;
	@JSONField(name = "notice")
	private String notice;
	@JSONField(name = "description")
	private String description;
	@JSONField(name = "sku")
	private BaseInfoSku sku;
	@JSONField(name = "date_info")
	private BaseInfoDateInfo dateInfo;
	@JSONField(name = "use_custom_code")
	private Boolean useCustomCode;
	@JSONField(name = "get_custom_code_mode")
	private String getCustomCodeMode;
	@JSONField(name = "bind_openid")
	private String bindOpenid;
	@JSONField(name = "service_phone")
	private String servicePhone;
	@JSONField(name = "location_id_list")
	private List<Integer> locationIdList;
	@JSONField(name = "use_all_locations")
	private String useAllLocations;
	@JSONField(name = "center_title")
	private String centerTitle;
	@JSONField(name = "center_sub_title")
	private String centerSubTitle;
	@JSONField(name = "center_url")
	private String centerUrl;
	@JSONField(name = "center_app_brand_user_name")
	private String centerAppBrandUserName;
	@JSONField(name = "center_app_brand_pass")
	private String centerAppBrandPass;
	@JSONField(name = "custom_url_name")
	private String customUrlName;
	@JSONField(name = "custom_url")
	private String customUrl;
	@JSONField(name = "custom_url_sub_title")
	private String customUrlSubTitle;
	@JSONField(name = "custom_app_brand_user_name")
	private String customAppBrandUserName;
	@JSONField(name = "custom_app_brand_pass")
	private String customAppBrandPass;
	@JSONField(name = "promotion_url_name")
	private String promotionUrlName;
	@JSONField(name = "promotion_url")
	private String promotionUrl;
	@JSONField(name = "promotion_url_sub_title")
	private String promotionUrlSubTitle;
	@JSONField(name = "promotion_app_brand_user_name")
	private String promotionAppBrandUserName;
	@JSONField(name = "promotion_app_brand_pass")
	private String promotionAppBrandPass;
	@JSONField(name = "get_limit")
	private Integer getLimit;
	@JSONField(name = "use_limit")
	private String useLimit;
	@JSONField(name = "can_share")
	private String canShare;
	@JSONField(name = "can_give_friend")
	private Boolean canGiveFriend;

}
