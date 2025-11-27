package com.liuchink.chinkutils.aliyun.dysms;

import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.dysmsapi20170525.models.QuerySendDetailsRequest;
import com.aliyun.dysmsapi20170525.models.QuerySendDetailsResponse;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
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
    private ChinkAliyunSmsUtils() {

    }

    /**
     *
     * 短信发送
     *
     * @param sendSmsRequest sendSmsRequest
     *
     * @author liugang
     * @since 2024/9/25 10:45
     */
    public static SendSmsResponse sendSms(Client client, SendSmsRequest sendSmsRequest) throws Exception {
        log.debug("aliyun-sendSms-req：{}", ChinkFastJson2Utils.toJsonString(sendSmsRequest));
        final SendSmsResponse sendSmsResponse = client.sendSms(sendSmsRequest);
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
    public static QuerySendDetailsResponse querySendDetails(Client client,
        QuerySendDetailsRequest querySendDetailsRequest) throws Exception {
        log.debug("aliyun-querySendDetails-req：{}", ChinkFastJson2Utils.toJsonString(querySendDetailsRequest));
        final QuerySendDetailsResponse querySendDetailsResponse = client.querySendDetails(querySendDetailsRequest);
        log.debug("aliyun-querySendDetails-resp：{}", ChinkFastJson2Utils.toJsonString(querySendDetailsResponse));
        return querySendDetailsResponse;
    }

}
