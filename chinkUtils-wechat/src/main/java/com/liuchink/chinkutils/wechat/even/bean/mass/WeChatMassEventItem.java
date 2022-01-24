package com.liuchink.chinkutils.wechat.even.bean.mass;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMassEventItem implements Serializable {
	private static final long serialVersionUID = -5928525090379089115L;
	@XStreamAlias("ArticleIdx")
	private Integer articleIdx;
	@XStreamAlias("UserDeclareState")
	private Integer userDeclareState;
	@XStreamAlias("AuditState")
	private Integer auditState;
	@XStreamAlias("OriginalArticleUrl")
	private String originalArticleUrl;
	@XStreamAlias("OriginalArticleType")
	private Integer originalArticleType;
	@XStreamAlias("CanReprint")
	private Integer canReprint;
	@XStreamAlias("NeedReplaceContent")
	private Integer needReplaceContent;
	@XStreamAlias("NeedShowReprintSource")
	private Integer needShowReprintSource;
}
