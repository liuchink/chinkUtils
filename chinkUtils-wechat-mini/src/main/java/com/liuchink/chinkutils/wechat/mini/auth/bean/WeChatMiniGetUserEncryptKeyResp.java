package com.liuchink.chinkutils.wechat.mini.auth.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 10:12
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatMiniGetUserEncryptKeyResp extends WeChatCommonResp {
	@JSONField(name = "key_info_list")
	private WeChatMiniGetUserEncryptKeyInfoListResp getUserEncryptKeyInfoListResp;
}
