package com.liuchink.chinkutils.dingtalk.common;

import com.aliyun.teaopenapi.models.Config;

/**
 * @author liugang
 */
public class ChinkUtilsDingTalkClient {
    private ChinkUtilsDingTalkClient() {

    }

    public static com.aliyun.dingtalkoauth2_1_0.Client getClient() throws Exception {
        Config config = new Config();
        config.protocol = "https";
        config.regionId = "central";
        return new com.aliyun.dingtalkoauth2_1_0.Client(config);
    }

    public static com.aliyun.dingtalkoauth2_1_0.Client getClient(Config config) throws Exception {
        return new com.aliyun.dingtalkoauth2_1_0.Client(config);
    }
}
