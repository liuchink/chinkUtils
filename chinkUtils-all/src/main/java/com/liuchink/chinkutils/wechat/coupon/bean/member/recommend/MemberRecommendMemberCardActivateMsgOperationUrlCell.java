package com.liuchink.chinkutils.wechat.coupon.bean.member.recommend;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since  2019/7/2 10:16
 */
@Data
public class MemberRecommendMemberCardActivateMsgOperationUrlCell {
	@JSONField(name = "card_id_list")
	private List<String> listCardIdList;
	@JSONField(name = "end_time")
	private String endTime;
	@JSONField(name = "text")
	private String text;
	@JSONField(name = "url")
	private String url;
}
