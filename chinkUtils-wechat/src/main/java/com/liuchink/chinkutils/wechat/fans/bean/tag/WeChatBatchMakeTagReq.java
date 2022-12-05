package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/5 16:27
 */
@Data
public class WeChatBatchMakeTagReq {
	@JSONField(name = "openid_list")
	private List<String> openidList;
	@JSONField(name = "tagid")
	private String tagId;
}
