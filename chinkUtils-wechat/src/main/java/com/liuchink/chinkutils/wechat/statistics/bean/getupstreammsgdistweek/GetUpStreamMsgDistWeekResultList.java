package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistweek;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息发送分布周数据
 *
 * @author liugang
 * @since 2018/5/3 10:30
 */
@Data
public class GetUpStreamMsgDistWeekResultList implements Serializable {
	private static final long serialVersionUID = 4530876215753949248L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "count_interval")
	private String countInterval;
	@JSONField(name = "msg_user")
	private String msgUser;

}
