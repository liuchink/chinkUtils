package com.liuchink.chinkutils.wechat.masssend.send;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 13:47
 */
@Data
public class WeChatMassTagMsgFilter implements Serializable {
	private static final long serialVersionUID = 3251601832198995362L;
	@JSONField(name = "is_to_all")
	private Boolean isToAll;
	@JSONField(name = "tag_id")
	private Integer tagId;
}
