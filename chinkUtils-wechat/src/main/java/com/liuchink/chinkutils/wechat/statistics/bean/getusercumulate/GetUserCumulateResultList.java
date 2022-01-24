package com.liuchink.chinkutils.wechat.statistics.bean.getusercumulate;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取累计用户数据
 *
 * @author liugang
 * @since 2018/5/2 16:11
 */
@Data
public class GetUserCumulateResultList implements Serializable {
	private static final long serialVersionUID = 5450217420988750240L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "cumulate_user")
	private String cumulateUser;

}
