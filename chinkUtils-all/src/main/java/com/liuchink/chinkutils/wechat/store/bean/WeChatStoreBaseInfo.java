package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatStoreBaseInfo {
    @JSONField(name = "business_name")
    private String businessName; // 门店名称

    @JSONField(name = "address")
    private String address; // 地址

    @JSONField(name = "telephone")
    private String telephone; // 联系电话

    @JSONField(name = "city")
    private String city; // 城市

    @JSONField(name = "province")
    private String province; // 省份

    @JSONField(name = "longitude")
    private Double longitude; // 经度

    @JSONField(name = "latitude")
    private Double latitude; // 纬度

    @JSONField(name = "photo_list")
    private List<WeChatStorePhoto> photoList; // 门店图片列表

    @JSONField(name = "open_time")
    private String openTime; // 营业时间

    @JSONField(name = "poi_id")
    private String poiId; // 门店id

    @JSONField(name = "status")
    private Integer status; // 门店状态

    @JSONField(name = "district")
    private String district; // 区域

    @JSONField(name = "qualification_num")
    private String qualificationNum; // 经营资质证件号

    @JSONField(name = "qualification_name")
    private String qualificationName; // 经营资质名称
}