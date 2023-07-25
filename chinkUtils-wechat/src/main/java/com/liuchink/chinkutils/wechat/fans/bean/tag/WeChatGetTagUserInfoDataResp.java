package com.liuchink.chinkutils.wechat.fans.bean.tag;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 16:18
 */
@Data
@ToString(callSuper = true)
public class WeChatGetTagUserInfoDataResp {
	@JSONField(name = "openid")
	private List<String> openid;
}
