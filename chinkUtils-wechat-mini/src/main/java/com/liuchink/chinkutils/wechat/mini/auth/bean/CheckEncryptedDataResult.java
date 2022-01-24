package com.liuchink.chinkutils.wechat.mini.auth.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2021/12/28 10:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CheckEncryptedDataResult extends WeChatCommonResult
		implements Serializable {
	private static final long serialVersionUID = -5417156377315994210L;
	@JSONField(name = "vaild")
	private Boolean vaild;
	@JSONField(name = "create_time")
	private String createTime;
}
