package com.liuchink.chinkutils.wechat.statistics.bean.getarticletotal;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/31 20:26
 */
@Data
public class GetArticleTotalResultDetails implements Serializable {
	private static final long serialVersionUID = 8733153120294216026L;
	@JSONField(name = "stat_date")
	private String statDate;
	@JSONField(name = "target_user")
	private String targetUser;
	@JSONField(name = "int_page_read_user")
	private String intPageReadUser;
	@JSONField(name = "int_page_read_count")
	private String intPageReadCount;
	@JSONField(name = "ori_page_read_user")
	private String oriPageReadUser;
	@JSONField(name = "ori_page_read_count")
	private String oriPageReadCount;
	@JSONField(name = "share_user")
	private String shareUser;
	@JSONField(name = "share_count")
	private String shareCount;
	@JSONField(name = "add_to_fav_user")
	private String addToFavUser;
	@JSONField(name = "add_to_fav_count")
	private String addToFavCount;
	@JSONField(name = "int_page_from_session_read_user")
	private String intPageFromSessionReadUser;
	@JSONField(name = "int_page_from_session_read_count")
	private String intPageFromSessionReadCount;
	@JSONField(name = "int_page_from_hist_msg_read_user")
	private String intPageFromHistMsgReadUser;
	@JSONField(name = "int_page_from_hist_msg_read_count")
	private String intPageFromHistMsgReadCount;
	@JSONField(name = "int_page_from_feed_read_user")
	private String intPageFromFeedReadUser;
	@JSONField(name = "int_page_from_feed_read_count")
	private String intPageFromFeedReadCount;
	@JSONField(name = "int_page_from_friends_read_user")
	private String intPageFromFriendsReadUser;
	@JSONField(name = "int_page_from_friends_read_count")
	private String intPageFromFriendsReadCount;
	@JSONField(name = "int_page_from_other_read_user")
	private String intPageFromOtherReadUser;
	@JSONField(name = "int_page_from_other_read_count")
	private String intPageFromOtherReadCount;
	@JSONField(name = "feed_share_from_session_user")
	private String feedShareFromSessionUser;
	@JSONField(name = "feed_share_from_session_cnt")
	private String feedShareFromSessionCnt;
	@JSONField(name = "feed_share_from_feed_user")
	private String feedShareFromFeedUser;
	@JSONField(name = "feed_share_from_feed_cnt")
	private String feedShareFromFeedCnt;
	@JSONField(name = "feed_share_from_other_user")
	private String feedShareFromOtherUser;
	@JSONField(name = "feed_share_from_other_cnt")
	private String feedShareFromOthercnt;
}
