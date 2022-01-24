package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgweek;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息发送周数据
 *
 * @author liugang
 * @since 2018/5/3 10:49
 */
@Data
public class GetUpStreamMsgWeekResultList implements Serializable {
	private static final long serialVersionUID = 4807447685400906392L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "msg_type")
	private String msgType;
	@JSONField(name = "msg_user")
	private String msgUser;
	@JSONField(name = "msg_count")
	private String msgCount;

}
