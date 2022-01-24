package com.liuchink.chinkutils.wechat.statistics.bean.getusershare;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取图文分享转发数据
 *
 * @author liugang
 * @since 2018/5/3 14:14
 */
@Data
public class GetUsershareResultList implements Serializable {
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "share_scene")
	private String shareScene;
	@JSONField(name = "share_count")
	private String shareCount;
	@JSONField(name = "share_user")
	private String shareUser;

}
