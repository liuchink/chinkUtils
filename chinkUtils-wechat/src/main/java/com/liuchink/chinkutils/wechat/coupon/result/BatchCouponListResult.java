package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 20:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class BatchCouponListResult extends WeChatCommonResult {
	private static final long serialVersionUID = -1146601421516019455L;

	public BatchCouponListResult() {
		this.listCardId = Lists.newArrayList();
	}

	@JSONField(name = "card_id_list")
	private List<String> listCardId;
	@JSONField(name = "total_num")
	private Integer totalNum;
}
