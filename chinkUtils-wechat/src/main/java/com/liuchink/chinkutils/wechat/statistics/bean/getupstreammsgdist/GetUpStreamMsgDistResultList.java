package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdist;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 获取消息发送分布数据
 *
 * @author liugang
 * @since 2018/5/3 10:33
 */
@Data
public class GetUpStreamMsgDistResultList implements Serializable {
	private static final long serialVersionUID = -8923784810395770427L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "count_interval")
	private String countInterval;
	@JSONField(name = "msg_user")
	private String msgUser;

}
