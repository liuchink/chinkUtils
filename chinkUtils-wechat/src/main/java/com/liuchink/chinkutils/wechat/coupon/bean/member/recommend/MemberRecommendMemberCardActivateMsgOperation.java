package com.liuchink.chinkutils.wechat.coupon.bean.member.recommend;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since  2019/7/2 10:16
 */
@Data
public class MemberRecommendMemberCardActivateMsgOperation {
	@JSONField(name = "url_cell")
	private MemberRecommendMemberCardActivateMsgOperationUrlCell memberRecommendMemberCardActivateMsgOperationUrlCell;
}
