package com.liuchink.chinkutils.wechat.statistics.bean.getarticletotal;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/31 20:26
 */
@Data
public class GetArticleTotalResultList implements Serializable {
	private static final long serialVersionUID = 7894824775146756376L;

	public GetArticleTotalResultList() {
		this.listGetArticleTotalResultDetails = Lists.newArrayList();
	}

	@JSONField(name = "ref_date")
	private String refDate;
	@JSONField(name = "msgid")
	private String msgid;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "details")
	private List<GetArticleTotalResultDetails> listGetArticleTotalResultDetails;

}
