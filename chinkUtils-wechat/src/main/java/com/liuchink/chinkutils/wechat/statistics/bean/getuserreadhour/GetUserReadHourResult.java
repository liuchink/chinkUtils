package com.liuchink.chinkutils.wechat.statistics.bean.getuserreadhour;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取图文统计分时数据
 *
 * @author liugang
 * @since  2018/5/3 14:11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserReadHourResult extends WeChatCommonResp {
	@JSONField(name = "list")
	private List<GetUserReadHourResultList> listGetUserReadHourResultList;

}
