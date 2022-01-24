package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * KfAccountList
 *
 * @author liugang
 * @since 2018/6/29 15:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatKfOnlineList extends WeChatCommonResult {
	private static final long serialVersionUID = -6099191389229522385L;

	public WeChatKfOnlineList() {
		this.listWeChatKfOnLine = Lists.newArrayList();
	}

	@JSONField(name = "kf_online_list")
	private List<WeChatKfOnLine> listWeChatKfOnLine;
}
