package com.liuchink.chinkutils.wechat.statistics.bean.getuserreadhour;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取图文统计分时数据
 *
 * @author liugang
 * @since 2018/5/3 14:11
 */
@Data
public class GetUserReadHourResultList implements Serializable {
	private static final long serialVersionUID = -6928633579991407800L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "ref_hour")
	private String refHour;
	@JSONField(name = "user_source")
	private String userSource;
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

}
