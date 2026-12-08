package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpdateStoreReq {
    @JSONField(name = "poi_id")
    private String poiId; // 门店id

    @JSONField(name = "pic_list")
    private String picList; // 门店图片，JSON字符串格式

    @JSONField(name = "contract_phone")
    private String contractPhone; // 联系电话

    @JSONField(name = "hour")
    private String hour; // 营业时间，格式 11:11-12:12

    @JSONField(name = "card_id")
    private String cardId; // 卡券id，不需要时可传空
}