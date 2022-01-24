package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsghour;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息分送分时数据
 *
 * @author liugang
 * @since 2018/5/3 10:37
 */
@Data
public class GetUpStreamMsgHourResultList implements Serializable {
	private static final long serialVersionUID = -3954880289100623171L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "ref_hour")
	private String refHour;
	@JSONField(name = "msg_type")
	private String msgType;
	@JSONField(name = "msg_user")
	private String msgUser;
	@JSONField(name = "msg_count")
	private String msgCount;

}
