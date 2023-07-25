package com.liuchink.chinkutils.wechat.customerservice.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * KfAccountList
 *
 * @author liugang
 * @since 2018/6/29 15:30
 */
@Data
public class WeChatKfOnLine  {
	@JSONField(name = "kf_account")
	private String kfAccount;
	@JSONField(name = "status")
	private String status;
	@JSONField(name = "kf_id")
	private String kfId;
	@JSONField(name = "accepted_case")
	private String acceptedCase;

}
