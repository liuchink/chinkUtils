package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatAddStoreReq {
    @JSONField(name = "map_poi_id")
    private String mapPoiId; // 从腾讯地图换取的位置点id

    @JSONField(name = "pic_list")
    private String picList; // 门店图片，JSON字符串格式

    @JSONField(name = "contract_phone")
    private String contractPhone; // 联系电话

    @JSONField(name = "hour")
    private String hour; // 营业时间，格式 11:11-12:12

    @JSONField(name = "credential")
    private String credential; // 经营资质证件号

    @JSONField(name = "company_name")
    private String companyName; // 非必填，主体名字

    @JSONField(name = "card_id")
    private String cardId; // 卡券id，不需要时可传空

    @JSONField(name = "qualification_list")
    private List<String> qualificationList; // 非必填，相关证明材料mediaid列表

    @JSONField(name = "poi_id")
    private String poiId; // 非必填，门店迁移时使用
}