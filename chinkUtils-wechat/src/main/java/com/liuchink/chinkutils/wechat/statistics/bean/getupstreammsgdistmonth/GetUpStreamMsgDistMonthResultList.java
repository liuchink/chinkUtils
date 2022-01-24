package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistmonth;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息发送分布月数据
 *
 * @author liugang
 * @since 2018/5/3 10:26
 */
@Data
public class GetUpStreamMsgDistMonthResultList implements Serializable {
	private static final long serialVersionUID = -8333362058916536264L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "count_interval")
	private String countInterval;
	@JSONField(name = "msg_user")
	private String msgUser;

}
