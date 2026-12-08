package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMapPoiItem {
    @JSONField(name = "branch_name")
    private String branchName; // 门店名称

    @JSONField(name = "address")
    private String address; // 地址描述

    @JSONField(name = "longitude")
    private Double longitude; // 经度

    @JSONField(name = "latitude")
    private Double latitude; // 纬度

    @JSONField(name = "telephone")
    private String telephone; // 电话号码

    @JSONField(name = "category")
    private String category; // 类目

    @JSONField(name = "sosomap_poi_uid")
    private String sosomapPoiUid; // 地图点位id

    @JSONField(name = "data_supply")
    private Integer dataSupply; // 地图数据

    @JSONField(name = "pic_urls")
    private List<String> picUrls; // 门店图片列表

    @JSONField(name = "card_id_list")
    private List<String> cardIdList; // 门店相应卡券列表
}