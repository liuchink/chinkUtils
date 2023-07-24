package com.liuchink.chinkutils.aliyun.dypns;

import com.aliyun.dypnsapi20170525.models.GetMobileResponse;
import com.aliyun.dypnsapi20170525.models.VerifyMobileResponse;
import com.liuchink.chinkutils.aliyun.AliyunClient;
import com.liuchink.chinkutils.aliyun.dypns.bean.AliyunDypnsGetMobileReq;
import com.liuchink.chinkutils.aliyun.dypns.bean.AliyunDypnsVerifyMobileReq;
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
     * @param aliyunDypnsGetMobileReq aliyunDypnsGetMobileReq
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public GetMobileResponse getMobile(AliyunDypnsGetMobileReq aliyunDypnsGetMobileReq) throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        com.aliyun.dypnsapi20170525.models.GetMobileRequest getMobileRequest =
            new com.aliyun.dypnsapi20170525.models.GetMobileRequest()
                .setAccessToken(aliyunDypnsGetMobileReq.getAccessToken()).setOutId(aliyunDypnsGetMobileReq.getOutId());
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        log.debug("阿里云-一键登录取号-请求报文：{}", ChinkFastJson2Utils.toJsonString(aliyunDypnsGetMobileReq));
        GetMobileResponse getMobileResponse =
            aliyunClient.getDypnsapi20170525Client().getMobileWithOptions(getMobileRequest, runtime);
        log.debug("阿里云-一键登录取号-应答报文：{}", ChinkFastJson2Utils.toJsonString(getMobileResponse));
        return getMobileResponse;
    }

    /**
     *
     * 本机号码校验认证
     *
     * @param aliyunDypnsVerifyMobileReq aliyunDypnsVerifyMobileReq
     *
     * @return com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse
     * @author liugang
     * @since 2023/7/6 16:23
     */
    public VerifyMobileResponse verifyMobile(AliyunDypnsVerifyMobileReq aliyunDypnsVerifyMobileReq) throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        com.aliyun.dypnsapi20170525.models.VerifyMobileRequest verifyMobileRequest =
            new com.aliyun.dypnsapi20170525.models.VerifyMobileRequest()
                .setAccessCode(aliyunDypnsVerifyMobileReq.getAccessCode())
                .setPhoneNumber(aliyunDypnsVerifyMobileReq.getPhoneNumber())
                .setOutId(aliyunDypnsVerifyMobileReq.getOutId());
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        log.debug("阿里云-本机号码校验认证-请求报文：{}", ChinkFastJson2Utils.toJsonString(aliyunDypnsVerifyMobileReq));
        VerifyMobileResponse verifyMobileResponse =
            aliyunClient.getDypnsapi20170525Client().verifyMobileWithOptions(verifyMobileRequest, runtime);
        log.debug("阿里云-本机号码校验认证-应答报文：{}", ChinkFastJson2Utils.toJsonString(verifyMobileResponse));
        return verifyMobileResponse;
    }
}
