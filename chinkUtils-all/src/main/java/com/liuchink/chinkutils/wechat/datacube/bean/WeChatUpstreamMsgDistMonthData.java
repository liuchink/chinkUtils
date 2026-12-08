package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpstreamMsgDistMonthData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "count_interval")
    private Integer countInterval; // 0-0, 1-1~5, 2-6~10, 3-10次以上

    @JSONField(name = "msg_user")
    private Integer msgUser; // 上行发送了消息的用户数
}