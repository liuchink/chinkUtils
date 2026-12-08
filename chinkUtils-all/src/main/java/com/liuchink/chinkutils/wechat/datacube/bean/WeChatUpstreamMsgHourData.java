package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpstreamMsgHourData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "ref_hour")
    private Integer refHour; // 数据的小时

    @JSONField(name = "msg_type")
    private Integer msgType; // 1-文字, 2-图片, 3-语音, 4-视频, 6-第三方应用消息(链接消息)

    @JSONField(name = "msg_user")
    private Integer msgUser; // 上行发送了消息的用户数

    @JSONField(name = "msg_count")
    private Integer msgCount; // 上行发送了消息的消息总数
}