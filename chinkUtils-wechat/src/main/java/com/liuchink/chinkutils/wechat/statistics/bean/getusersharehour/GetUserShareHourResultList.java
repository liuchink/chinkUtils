package com.liuchink.chinkutils.wechat.statistics.bean.getusersharehour;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取图文分享转发每日数据
 *
 * @author liugang
 * @since 2018/5/3 14:16
 */
@Data
public class GetUserShareHourResultList implements Serializable {
	private static final long serialVersionUID = -865686327334586213L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "ref_hour")
	private String refHour;
	@JSONField(name = "share_scene")
	private String shareScene;
	@JSONField(name = "share_count")
	private String shareCount;
	@JSONField(name = "share_user")
	private String shareUser;

}
