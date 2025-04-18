package com.liuchink.chinkutils.aliyun.dypns;

import com.aliyun.dypnsapi20170525.models.GetMobileRequest;
import com.aliyun.dypnsapi20170525.models.GetMobileResponse;
import com.aliyun.dypnsapi20170525.models.VerifyMobileRequest;
import com.aliyun.dypnsapi20170525.models.VerifyMobileResponse;
import com.aliyun.teautil.models.RuntimeOptions;
import com.liuchink.chinkutils.aliyun.AliyunClient;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import lombok.extern.slf4j.Slf4j;

/**
 * 阿里云短信
 *
 * @author liugang
 * @since 2023/7/6 16:20
 */
@Slf4j
public class ChinkAliyunDypnsUtils {
    public ChinkAliyunDypnsUtils(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
    }

    private final String accessKeyId;
    private final String accessKeySecret;

    /**
     *
     * 一键登录取号
     *
     * @param getMobileRequest getMobileRequest
     * @param runtimeOptions runtimeOptions
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public GetMobileResponse getMobile(GetMobileRequest getMobileRequest, RuntimeOptions runtimeOptions)
        throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        log.debug("aliyun-getMobile-req：{}", ChinkFastJson2Utils.toJsonString(getMobileRequest));
        GetMobileResponse getMobileResponse =
            aliyunClient.getDypnsapi20170525Client().getMobileWithOptions(getMobileRequest, runtimeOptions);
        log.debug("aliyun-getMobile-resp：{}", ChinkFastJson2Utils.toJsonString(getMobileResponse));
        return getMobileResponse;
    }

    /**
     *
     * 本机号码校验认证
     *
     * @param verifyMobileRequest verifyMobileRequest
     * @param runtimeOptions runtimeOptions
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public VerifyMobileResponse verifyMobile(VerifyMobileRequest verifyMobileRequest, RuntimeOptions runtimeOptions)
        throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        log.debug("aliyun-verifyMobile-req：{}", ChinkFastJson2Utils.toJsonString(verifyMobileRequest));
        VerifyMobileResponse verifyMobileResponse =
            aliyunClient.getDypnsapi20170525Client().verifyMobileWithOptions(verifyMobileRequest, runtimeOptions);
        log.debug("aliyun-verifyMobile-resp：{}", ChinkFastJson2Utils.toJsonString(verifyMobileResponse));
        return verifyMobileResponse;
    }
}
