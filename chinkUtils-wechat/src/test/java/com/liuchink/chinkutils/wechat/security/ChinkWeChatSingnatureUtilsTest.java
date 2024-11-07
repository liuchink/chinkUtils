package com.liuchink.chinkutils.wechat.security;

import java.util.Map;

import org.junit.Test;

import com.google.common.collect.Maps;

/**
 * @author liugang
 * @since 2024/11/7 9:58
 */
public class ChinkWeChatSingnatureUtilsTest {

    @Test
    public void paySign() {
        Map<String, String> map = Maps.newTreeMap();
        map.put("appid", "appid");
        map.put("mch_id", "mch_id");
        map.put("nonce_str", "nonce_str");
        map.put("body", "body");
        // Map<String, String> signMap = Maps.newTreeMap();
        // signMap.putAll(map);
        ChinkWeChatSingnatureUtils.paySign(map, "key");
    }
}