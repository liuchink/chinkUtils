package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniSetUpdatableMsgReq {
    @JSONField(name = "activity_id")
    private String activityId; // 动态消息的ID

    @JSONField(name = "target_state")
    private Integer targetState; // 0-未开始，1-已开始

    @JSONField(name = "template_info")
    private WeChatMiniTemplateInfo templateInfo; // 模板信息
}