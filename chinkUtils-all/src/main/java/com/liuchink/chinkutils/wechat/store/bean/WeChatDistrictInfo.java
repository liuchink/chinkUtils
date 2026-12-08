package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDistrictInfo {
    @JSONField(name = "id")
    private String id; // 区域id

    @JSONField(name = "name")
    private String name; // 省市区简要名称

    @JSONField(name = "fullname")
    private String fullname; // 省市区完整名称

    @JSONField(name = "pinyin")
    private List<String> pinyin; // 省市区拼音列表

    @JSONField(name = "location")
    private WeChatDistrictLocation location; // 坐标

    @JSONField(name = "cidx")
    private List<Integer> cidx; // 下属地区所有id
}