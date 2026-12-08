package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUserShareHourData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "ref_hour")
    private Integer refHour;

    @JSONField(name = "share_user")
    private Integer shareUser; // 分享的人数

    @JSONField(name = "share_count")
    private Integer shareCount; // 分享的次数

    @JSONField(name = "share_scene")
    private Integer shareScene; // 分享场景：1-好友转发，2-朋友圈，255-其他
}