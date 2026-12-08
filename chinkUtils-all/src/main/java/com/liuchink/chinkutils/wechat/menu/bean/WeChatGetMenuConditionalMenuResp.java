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
public class WeChatGetMenuConditionalMenuResp {
    @JSONField(name = "menuid")
    private String menuid;
    @JSONField(name = "button")
    private List<WeChatGetMenuConditionalMenuButtonResp> listWeChatGetMenuConditionalMenuButtonResp;
    @JSONField(name = "matchrule")
    private WeChatGetMenuConditionalMenuMatchruleResp weChatGetMenuConditionalMenuMatchruleResp;

}
