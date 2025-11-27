package com.liuchink.chinkutils.aliyun;

/**
 * @author liugang
 * @since 2023/7/6 17:00
 */
public class ChinkAliyunClient {
    public ChinkAliyunClient(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
    }

    private final String accessKeyId;
    private final String accessKeySecret;

    /**
     *
     * 获取客户端
     *
     * @return com.aliyun.dysmsapi20170525.Client
     * @author liugang
     * @since 2023/7/6 17:06
     */
    public com.aliyun.dysmsapi20170525.Client getDysmsapi20170525Client() throws Exception {
        com.aliyun.teaopenapi.models.Config config =
            new com.aliyun.teaopenapi.models.Config().setAccessKeyId(accessKeyId).setAccessKeySecret(accessKeySecret);
        config.endpoint = "dysmsapi.aliyuncs.com";
        return new com.aliyun.dysmsapi20170525.Client(config);
    }

    /**
     *
     * 获取客户端
     *
     * @return com.aliyun.dysmsapi20170525.Client
     * @author liugang
     * @since 2023/7/6 17:06
     */
    public com.aliyun.dysmsapi20170525.Client getDysmsapi20170525Client(com.aliyun.teaopenapi.models.Config config)
        throws Exception {
        return new com.aliyun.dysmsapi20170525.Client(config);
    }

    /**
     *
     * 获取客户端
     *
     * @return com.aliyun.dysmsapi20170525.Client
     * @author liugang
     * @since 2023/7/6 17:06
     */
    public com.aliyun.dypnsapi20170525.Client getDypnsapi20170525Client() throws Exception {
        com.aliyun.teaopenapi.models.Config config =
            new com.aliyun.teaopenapi.models.Config().setAccessKeyId(accessKeyId).setAccessKeySecret(accessKeySecret);
        config.endpoint = "dypnsapi.aliyuncs.com";
        return new com.aliyun.dypnsapi20170525.Client(config);
    }

    /**
     *
     * 获取客户端
     *
     * @return com.aliyun.dysmsapi20170525.Client
     * @author liugang
     * @since 2023/7/6 17:06
     */
    public com.aliyun.dypnsapi20170525.Client getDypnsapi20170525Client(com.aliyun.teaopenapi.models.Config config)
        throws Exception {
        return new com.aliyun.dypnsapi20170525.Client(config);
    }
}
