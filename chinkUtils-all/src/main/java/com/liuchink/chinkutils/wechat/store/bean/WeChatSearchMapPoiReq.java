package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatSearchMapPoiReq {
    @JSONField(name = "districtid")
    private Integer districtId; // 对应拉取省市区信息接口中的id字段

    @JSONField(name = "keyword")
    private String keyword; // 搜索的关键词
}