package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/5 17:04
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatGetGetIdListResp extends WeChatCommonResp {
	@JSONField(name = "tagid_list")
	private List<String> list;
}
