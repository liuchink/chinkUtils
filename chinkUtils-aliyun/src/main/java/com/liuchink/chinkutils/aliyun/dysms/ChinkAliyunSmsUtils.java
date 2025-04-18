package com.liuchink.chinkutils.aliyun.dysms;

import com.aliyun.dysmsapi20170525.models.QuerySendDetailsRequest;
import com.aliyun.dysmsapi20170525.models.QuerySendDetailsResponse;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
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
public class ChinkAliyunSmsUtils {
    public ChinkAliyunSmsUtils(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
    }

    private final String accessKeyId;
    private final String accessKeySecret;

    /**
     *
     * 短信发送
     *
     * @param sendSmsRequest sendSmsRequest
     *
     * @author liugang
     * @since 2024/9/25 10:45
     */
    public SendSmsResponse sendSms(SendSmsRequest sendSmsRequest) throws Exception {
        log.debug("aliyun-sendSms-req：{}", ChinkFastJson2Utils.toJsonString(sendSmsRequest));
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        final SendSmsResponse sendSmsResponse = aliyunClient.getDysmsapi20170525Client().sendSms(sendSmsRequest);
        log.debug("aliyun-sendSms-resp：{}", ChinkFastJson2Utils.toJsonString(sendSmsResponse));
        return sendSmsResponse;
    }

    /**
     *
     * 查询短信发送详情
     *
     * @param querySendDetailsRequest aliyunSmsSendReq
     *
     * @author liugang
     * @since 2024/9/25 10:45
     */
    public QuerySendDetailsResponse querySendDetails(QuerySendDetailsRequest querySendDetailsRequest) throws Exception {
        AliyunClient aliyunClient = new AliyunClient(accessKeyId, accessKeySecret);
        log.debug("aliyun-querySendDetails-req：{}", ChinkFastJson2Utils.toJsonString(querySendDetailsRequest));
        final QuerySendDetailsResponse querySendDetailsResponse =
            aliyunClient.getDysmsapi20170525Client().querySendDetails(querySendDetailsRequest);
        log.debug("aliyun-querySendDetails-resp：{}", ChinkFastJson2Utils.toJsonString(querySendDetailsResponse));
        return querySendDetailsResponse;
    }

}
