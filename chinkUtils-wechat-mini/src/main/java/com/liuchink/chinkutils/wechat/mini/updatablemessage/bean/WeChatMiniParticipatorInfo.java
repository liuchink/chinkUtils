package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniParticipatorInfo {
    @JSONField(name = "group_openid")
    private String groupOpenId; // 聊天室用户的GroupOpenID

    @JSONField(name = "state")
    private Integer state; // 0-未完成，1-已完成（目前只支持设置为1）
}