package com.liuchink.chinkutils.wechat.fans.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatTagResultTag implements Serializable {
	private static final long serialVersionUID = -1394563310773991831L;
	@JSONField(name = "id")
	private Integer id;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "count")
	private String count;
}
