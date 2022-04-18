package com.liuchink.chinkutils.dingtalk.common;

import com.aliyun.teaopenapi.models.Config;

/**
 * @author liugang
 */
public class DingTalkCreateClient {
	private DingTalkCreateClient() {

	}

	public static com.aliyun.dingtalkoauth2_1_0.Client createClient()
			throws Exception {
		Config config = new Config();
		config.protocol = "https";
		config.regionId = "central";
		return new com.aliyun.dingtalkoauth2_1_0.Client(config);
	}
}
