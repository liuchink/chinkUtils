package com.liuchink.chinkutils.wechat.masssend;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.masssend.bean.*;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassOpenIdMsgReq;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassPreviewMsgReq;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassTagMsgReq;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * 微信群发工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:52
 */
@Slf4j
public final class ChinkWeChatMassSendUtils {

    private ChinkWeChatMassSendUtils() {}

    /**
     * 微信根据标签进行群发
     *
     * @param accessToken accessToken
     * @param weChatMassTagMsg weChatMassTagMsg
     * @return com.liuchink.chinkutils.wechat.masssend.bean.MassResp
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatSendMessageByTagResp sendMessageByTag(String accessToken, WeChatMassTagMsgReq weChatMassTagMsg)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/sendall?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatMassTagMsg);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatSendMessageByTagResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-wechat-sendMessageByTag");
    }

    /**
     * 微信根据OpenID列表群发
     *
     * @param accessToken accessToken
     * @param weChatMassOpenIdMsg weChatMassOpenIdMsg
     * @return com.liuchink.chinkutils.wechat.masssend.bean.MassResp
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMassResp sendMessageByOpenId(String accessToken, WeChatMassOpenIdMsgReq weChatMassOpenIdMsg)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/send?access_token=" + accessToken;
        // 解决微信openid群发要求群发数量必须大于1的问题
        if (weChatMassOpenIdMsg.getToUser().size() == 1) {
            weChatMassOpenIdMsg.getToUser().add("");
        }
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatMassOpenIdMsg);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-wechat-sendMessageByOpenId");
    }

    /**
     * 微信删除群发
     *
     * @param accessToken accessToken
     * @param weChatDeleteMessageReq weChatDeleteMessageReq
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp deleteMessage(String accessToken, WeChatDeleteMessageReq weChatDeleteMessageReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatDeleteMessageReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-deleteMessage");
    }

    /**
     * 微信预览接口
     *
     * @param accessToken accessToken
     * @param weChatMassPreviewMsgReq weChatMassPreviewMsg
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp previewMessage(String accessToken, WeChatMassPreviewMsgReq weChatMassPreviewMsgReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/preview?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatMassPreviewMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-previewMessage");
    }

    /**
     * 微信查询群发消息发送状态
     *
     * @param accessToken accessToken
     * @param msgId msgId
     * @return com.liuchink.chinkutils.wechat.masssend.Resp.WeChatMassResult
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMessageStatusResp getMessageStatus(String accessToken, String msgId)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/get?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("msg_id", msgId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMessageStatusResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-getMessageStatus");
    }

    /**
     * 微信获取发送速度
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.wechat.masssend.Resp.WeChatMassSpeedResult
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMassSpeedResp getSpeed(String accessToken) throws NoSuchAlgorithmException, IOException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/get?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassSpeedResp.class, url, null,
            "chinkUtils-wechat-sendMessage-getSpeed");
    }

    /**
     * 微信设置发送速度
     *
     * @param accessToken accessToken
     * @param speed speed
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @throws IOException IOException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp setSpeed(String accessToken, Integer speed) throws NoSuchAlgorithmException,
        IOException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/set?access_token=" + accessToken;
        Map<String, Integer> map = Maps.newHashMap();
        map.put("speed", speed);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-setSpeed");
    }

    /**
     *
     * 发送一次性订阅消息
     *
     * @param accessToken accessToken
     * @param weChatSubscribeReq weChatSubscribeReq
     * @return com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp
     * @author liugang
     * @since 2026/8/26 14:42
     */
    public static WeChatCommonResp subscribe(String accessToken, WeChatSubscribeReq weChatSubscribeReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/template/subscribe?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatSubscribeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-sendMessage-subscribe");
    }

    /**
     *
     * 获取自动回复规则
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp
     * @author liugang
     * @since 2026/8/26 14:42
     */
    public static WeChatAutoReplyResp getCurrentAutoreplyInfo(String accessToken) throws NoSuchAlgorithmException,
        IOException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/get_current_autoreply_info?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatAutoReplyResp.class, url,
            "chinkUtils-wechat-sendMessage-getCurrentAutoreplyInfo");
    }
}
