package com.liuchink.chinkutils.wechat.freepublish.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatFreePublishGetResp extends WeChatCommonResp {

    @JSONField(name = "publish_id")
    private String publishId;

    @JSONField(name = "publish_status")
    private Integer publishStatus; // 0:成功,1:发布中,2:原创失败,3:常规失败,4:平台审核不通过,5:成功后用户删除所有文章,6:成功后系统封禁所有文章

    @JSONField(name = "article_id")
    private String articleId;

    @JSONField(name = "article_detail")
    private WeChatFreePublishGetArticleDetail articleDetail;

    @JSONField(name = "fail_idx")
    private List<Integer> failIdx;
}