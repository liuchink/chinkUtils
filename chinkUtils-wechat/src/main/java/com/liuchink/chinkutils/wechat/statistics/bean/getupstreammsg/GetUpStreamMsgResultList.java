package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsg;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息发送概况数据
 *
 * @author liugang
 * @since 2018/5/3 10:47
 */
@Data
public class GetUpStreamMsgResultList implements Serializable {
	private static final long serialVersionUID = 5653033242603073202L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "msg_type")
	private String msgType;
	@JSONField(name = "msg_user")
	private String msgUser;
	@JSONField(name = "msg_count")
	private String msgCount;
}
