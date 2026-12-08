package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatGetDistrictListResp extends WeChatCommonResp {

    @JSONField(name = "status")
    private Integer status; // 状态码

    @JSONField(name = "message")
    private String message; // 状态描述

    @JSONField(name = "data_version")
    private String dataVersion; // 数据版本

    @JSONField(name = "result")
    private List<List<WeChatDistrictInfo>> result; // 二维数组，分别代表省市区
}