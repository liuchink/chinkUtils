package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatBatchGetUserInfoReq {
    @JSONField(name = "user_list")
    private List<WeChatBatchGetUserInfoItem> userList;
}