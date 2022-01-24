package com.liuchink.chinkutils.wechat.statistics.bean.getusersummary;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取用户增减数据
 *
 * @author liugang
 * @since 2018/5/2 16:11
 */
@Data
public class GetUserSumMaryResultList implements Serializable {
	private static final long serialVersionUID = 1060311020327157132L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "user_source")
	private String userSource;
	@JSONField(name = "new_user")
	private String newUser;
	@JSONField(name = "cancel_user")
	private String cancelUser;

}
