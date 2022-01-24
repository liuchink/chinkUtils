package com.liuchink.chinkutils.wechat.statistics.bean.getarticlesummary;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/31 20:25
 */
@Data
public class GetArticleSummaryResultList implements Serializable {
	private static final long serialVersionUID = 4242590493471329743L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "msgid")
	private String msgid;
	@JSONField(name = "title")
	private String title;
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
	@JSONField(name = "add_to_fav_user")
	private String addToFavUser;
	@JSONField(name = "add_to_fav_count")
	private String addToFavCount;
}
