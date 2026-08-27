package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniAddTemplateReq {
    @JSONField(name = "tid")
    private String tid; // 模板标题id

    @JSONField(name = "kidList")
    private List<Integer> kidList; // 模板关键词列表，顺序可自由搭配，最多5个，最少2个

    @JSONField(name = "sceneDesc")
    private String sceneDesc; // 服务场景描述，15个字以内
}