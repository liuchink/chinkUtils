package com.liuchink.chinkutils.wechat.fans.bean.tag;


import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 17:04
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatGetGetIdListResult extends WeChatCommonResponse {
	@JSONField(name = "tagid_list")
	private List<String> list;
}
