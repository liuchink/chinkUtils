package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCreateMapPoiReq {
    @JSONField(name = "name")
    private String name; // 门店名称

    @JSONField(name = "longitude")
    private String longitude; // 经度

    @JSONField(name = "latitude")
    private String latitude; // 纬度

    @JSONField(name = "province")
    private String province; // 省份

    @JSONField(name = "city")
    private String city; // 城市

    @JSONField(name = "district")
    private String district; // 区

    @JSONField(name = "address")
    private String address; // 详细地址

    @JSONField(name = "category")
    private String category; // 类目，如"美食:中餐厅"

    @JSONField(name = "telephone")
    private String telephone; // 电话，可多个，使用英文分号间隔

    @JSONField(name = "photo")
    private String photo; // 门店图片URL

    @JSONField(name = "license")
    private String license; // 营业执照URL

    @JSONField(name = "introduct")
    private String introduct; // 介绍

    @JSONField(name = "districtid")
    private String districtId; // 腾讯地图拉取省市区信息接口返回的id

    @JSONField(name = "poi_id")
    private String poiId; // 如果是迁移门店，必须填poi_id字段
}