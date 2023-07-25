package com.liuchink.chinkutils.wechat.fans.bean.user;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatGetBlackListResult extends WeChatCommonResult {
	@JSONField(name = "total")
	private Integer total;
	@JSONField(name = "count")
	private Integer count;
	@JSONField(name = "data")
	private WeChatGetBlackListDataResult data;
	@JSONField(name = "next_openid")
	private String nextOpenid;
}
