package com.liuchink.chinkutils.wechat.mini.auth.bean;


import java.io.Serializable;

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
public class GetPluginOpenPidResult extends WeChatCommonResult
		implements Serializable {
	private static final long serialVersionUID = 860266253110783996L;
}
