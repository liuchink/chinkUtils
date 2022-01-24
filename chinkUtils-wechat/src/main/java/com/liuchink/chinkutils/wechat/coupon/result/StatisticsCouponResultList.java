package com.liuchink.chinkutils.wechat.coupon.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/1 20:42
 */
@Data
public class StatisticsCouponResultList implements Serializable {
	private static final long serialVersionUID = -4472238164537392866L;
	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "view_cnt")
	private Integer viewCnt;
	@JSONField(name = "view_user")
	private Integer viewUser;
	@JSONField(name = "receive_cnt")
	private Integer receiveCnt;
	@JSONField(name = "receive_user")
	private Integer receiveUser;
	@JSONField(name = "verify_cnt")
	private Integer verifyCnt;
	@JSONField(name = "verify_user")
	private Integer verifyUser;
	@JSONField(name = "given_cnt")
	private Integer givenCnt;
	@JSONField(name = "given_user")
	private Integer givenUser;
	@JSONField(name = "expire_cnt")
	private Integer expireCnt;
	@JSONField(name = "expire_user")
	private Integer expireUser;
}
