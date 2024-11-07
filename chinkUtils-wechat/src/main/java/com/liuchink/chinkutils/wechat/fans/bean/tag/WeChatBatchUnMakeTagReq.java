package com.liuchink.chinkutils.wechat.fans.bean.tag;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/12/5 16:27
 */
@Data
public class WeChatBatchUnMakeTagReq {
	@JSONField(name = "openid_list")
	private List<String> openidList;
	@JSONField(name = "tagid")
	private String tagId;
}
