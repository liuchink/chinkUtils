package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * 微信菜单返回结果集
 *
 * @author liuchink
 * @since 2018/1/3 10:12
 */
@Data
@ToString(callSuper = true)
public class WeChatGetMenuConditionalMenuButtonResp {
    @JSONField(name = "sub_button")
    private List<WeChatGetMenuConditionalMenuSubButtonResp> listWeChatGetMenuConditionalMenuSubButtonResp;
    @JSONField(name = "type")
    private String type;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "key")
    private String key;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "media_id")
    private String mediaId;
    @JSONField(name = "appid")
    private String appId;
    @JSONField(name = "pagepath")
    private String pagePath;
    @JSONField(name = "article_id")
    private String articleId;
}
