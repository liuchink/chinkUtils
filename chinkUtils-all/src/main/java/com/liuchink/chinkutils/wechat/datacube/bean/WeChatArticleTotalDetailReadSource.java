package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalDetailReadSource {
    @JSONField(name = "user_count")
    private Integer userCount; // 阅读人数

    @JSONField(name = "scene_desc")
    private String sceneDesc; // 全部、公众号消息、聊天会话、朋友圈、公众号主页、其他、推荐、搜一搜
}