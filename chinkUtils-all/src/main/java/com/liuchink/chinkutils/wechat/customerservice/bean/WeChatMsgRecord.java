package com.liuchink.chinkutils.wechat.customerservice.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMsgRecord {
    @JSONField(name = "openid")
    private String openId;

    @JSONField(name = "opercode")
    private Integer operCode; // 2002-客服发送，2003-客服接收

    @JSONField(name = "text")
    private String text; // 聊天内容，图片语音视频为[image][voice][video]

    @JSONField(name = "time")
    private Integer time; // 操作时间，unix时间戳

    @JSONField(name = "worker")
    private String worker; // 完整客服账号
}