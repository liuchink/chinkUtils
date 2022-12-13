package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
public class WeChatFansListDataResult {
    @JSONField(name = "openid")
    private List<String> openid;
}
