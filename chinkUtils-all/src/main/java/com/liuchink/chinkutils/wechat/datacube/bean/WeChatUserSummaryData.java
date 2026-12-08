package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUserSummaryData {
    @JSONField(name = "ref_date")
    private String refDate;

    @JSONField(name = "user_source")
    private Integer userSource; // 0-其他,1-公众号搜索,17-名片分享,30-扫描二维码,57-文章内账号名称,100-微信广告,161-他人转载,149-小程序关注,200-视频号,201-直播

    @JSONField(name = "new_user")
    private Integer newUser;

    @JSONField(name = "cancel_user")
    private Integer cancelUser;
}