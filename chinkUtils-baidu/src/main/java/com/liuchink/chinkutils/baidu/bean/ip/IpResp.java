package com.liuchink.chinkutils.baidu.bean.ip;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class IpResp extends BaiDuMapResult  {

	private String address;
	@JSONField(name = "content")
	private IpRespContent ipRespContent;
}
