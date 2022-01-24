package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 卡券高级信息-封面摘要结构体名称
 *
 * @author liugang
 * @since 2018/7/17 9:25
 */
@Data
public class AdvancedInfoAbstracts implements Serializable {
	private static final long serialVersionUID = -3100769596287780880L;
	@JSONField(name = "abstract")
	private String abstracts;
	@JSONField(name = "icon_url_list")
	private List<String> iconUrlList;

	public AdvancedInfoAbstracts() {
		this.iconUrlList = Lists.newArrayList();
	}
}
