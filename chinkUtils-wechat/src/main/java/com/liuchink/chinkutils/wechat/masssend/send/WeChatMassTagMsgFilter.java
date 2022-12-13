package com.liuchink.chinkutils.wechat.masssend.send;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 13:47
 */
@Data
public class WeChatMassTagMsgFilter {
	@JSONField(name = "is_to_all")
	private Boolean isToAll;
	@JSONField(name = "tag_id")
	private Integer tagId;
}
