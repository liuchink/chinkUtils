package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniNotifyInfo {
    @JSONField(name = "notify_type")
    private Integer notifyType; // 卡片id

    @JSONField(name = "content_json")
    private String contentJson; // 上次有效推送的卡片状态与状态相关字段

    @JSONField(name = "code_state")
    private Integer codeState; // 0-正常；1-有风险；2-异常；10-用户拒收本次code

    @JSONField(name = "code_expire_time")
    private Long codeExpireTime; // code过期时间，秒级时间戳
}