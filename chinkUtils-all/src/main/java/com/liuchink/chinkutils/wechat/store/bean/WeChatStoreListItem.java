package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatStoreListItem {
    @JSONField(name = "poi_id")
    private String poiId; // 门店id

    @JSONField(name = "business_name")
    private String businessName; // 门店名称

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

    @JSONField(name = "telephone")
    private String telephone; // 电话，可多个，使用英文分号间隔

    @JSONField(name = "photo_list")
    private List<WeChatStoreListPhoto> photoList; // 门店图片列表

    @JSONField(name = "qualification_name")
    private String qualificationName; // 营业执照的名称

    @JSONField(name = "qualification_num")
    private String qualificationNum; // 营业执照号

    @JSONField(name = "open_time")
    private String openTime; // 门店开放时间

    @JSONField(name = "status")
    private Integer status; // 审核结果：1-审核通过，2-审核中，3-审核失败
}