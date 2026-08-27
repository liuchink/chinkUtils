package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniSetChatToolMsgReq {
    @JSONField(name = "activity_id")
    private String activityId; // 动态消息的ID

    @JSONField(name = "target_state")
    private Integer targetState; // 动态消息修改后的状态

    @JSONField(name = "template_id")
    private String templateId; // 模板id

    @JSONField(name = "participator_info_list")
    private List<WeChatMiniParticipatorInfo> participatorInfoList; // 非必填，更新后的聊天室成员状态

    @JSONField(name = "version_type")
    private Integer versionType; // 0-正式版，1-开发版，2-体验版
}