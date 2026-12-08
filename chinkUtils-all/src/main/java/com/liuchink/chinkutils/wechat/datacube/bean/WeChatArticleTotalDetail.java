package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalDetail {
    @JSONField(name = "stat_date")
    private String statDate;

    @JSONField(name = "target_user")
    private Integer targetUser;

    @JSONField(name = "int_page_read_user")
    private Integer intPageReadUser;

    @JSONField(name = "int_page_read_count")
    private Integer intPageReadCount;

    @JSONField(name = "ori_page_read_user")
    private Integer oriPageReadUser;

    @JSONField(name = "ori_page_read_count")
    private Integer oriPageReadCount;

    @JSONField(name = "share_user")
    private Integer shareUser;

    @JSONField(name = "share_count")
    private Integer shareCount;

    @JSONField(name = "add_to_fav_user")
    private Integer addToFavUser;

    @JSONField(name = "add_to_fav_count")
    private Integer addToFavCount;

    @JSONField(name = "int_page_from_session_read_user")
    private Integer intPageFromSessionReadUser;

    @JSONField(name = "int_page_from_session_read_count")
    private Integer intPageFromSessionReadCount;

    @JSONField(name = "int_page_from_hist_msg_read_user")
    private Integer intPageFromHistMsgReadUser;

    @JSONField(name = "int_page_from_hist_msg_read_count")
    private Integer intPageFromHistMsgReadCount;

    @JSONField(name = "int_page_from_feed_read_user")
    private Integer intPageFromFeedReadUser;

    @JSONField(name = "int_page_from_feed_read_count")
    private Integer intPageFromFeedReadCount;

    @JSONField(name = "int_page_from_friends_read_user")
    private Integer intPageFromFriendsReadUser;

    @JSONField(name = "int_page_from_friends_read_count")
    private Integer intPageFromFriendsReadCount;

    @JSONField(name = "int_page_from_other_read_user")
    private Integer intPageFromOtherReadUser;

    @JSONField(name = "int_page_from_other_read_count")
    private Integer intPageFromOtherReadCount;

    @JSONField(name = "feed_share_from_session_user")
    private Integer feedShareFromSessionUser;

    @JSONField(name = "feed_share_from_session_cnt")
    private Integer feedShareFromSessionCnt;

    @JSONField(name = "feed_share_from_feed_user")
    private Integer feedShareFromFeedUser;

    @JSONField(name = "feed_share_from_feed_cnt")
    private Integer feedShareFromFeedCnt;

    @JSONField(name = "feed_share_from_other_user")
    private Integer feedShareFromOtherUser;

    @JSONField(name = "feed_share_from_other_cnt")
    private Integer feedShareFromOtherCnt;

    @JSONField(name = "int_page_from_kanyikan_read_user")
    private Integer intPageFromKanyikanReadUser;

    @JSONField(name = "int_page_from_kanyikan_read_count")
    private Integer intPageFromKanyikanReadCount;

    @JSONField(name = "int_page_from_souyisou_read_user")
    private Integer intPageFromSouyisouReadUser;

    @JSONField(name = "int_page_from_souyisou_read_count")
    private Integer intPageFromSouyisouReadCount;
}