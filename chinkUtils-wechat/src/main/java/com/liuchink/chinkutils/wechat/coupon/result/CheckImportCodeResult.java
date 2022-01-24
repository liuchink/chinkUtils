package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2019/6/29 22:48
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CheckImportCodeResult extends WeChatCommonResult {
	private static final long serialVersionUID = 2284500522222606380L;

	public CheckImportCodeResult() {
		this.listExistCode = Lists.newArrayList();
		this.listNotExistCode = Lists.newArrayList();
	}

	@JSONField(name = "exist_code")
	private List<String> listExistCode;
	@JSONField(name = "not_exist_code")
	private List<String> listNotExistCode;
}
