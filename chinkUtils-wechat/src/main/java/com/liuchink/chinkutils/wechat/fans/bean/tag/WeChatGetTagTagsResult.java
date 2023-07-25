package com.liuchink.chinkutils.wechat.fans.bean.tag;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 15:30
 */
@Data
@ToString(callSuper = true)
public class WeChatGetTagTagsResult {
	@JSONField(name = "id")
	private String id;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "count")
	private Integer count;
}
