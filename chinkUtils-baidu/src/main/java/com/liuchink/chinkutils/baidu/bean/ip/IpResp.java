package com.liuchink.chinkutils.baidu.bean.ip;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;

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
public class IpResp extends BaiDuMapResp implements Serializable {
	private static final long serialVersionUID = -1719761766991035369L;

	private String address;
	@JSONField(name = "content")
	private IpRespContent ipRespContent;
}
