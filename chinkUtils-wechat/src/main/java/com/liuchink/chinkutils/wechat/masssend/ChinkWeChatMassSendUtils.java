package com.liuchink.chinkutils.wechat.masssend;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.masssend.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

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
     * 删除群发消息
     *
     * @param accessToken accessToken
     * @param weChatDeleteMassMsgReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteMassMsg(String accessToken, WeChatDeleteMassMsgReq weChatDeleteMassMsgReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatDeleteMassMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mass-delete");
    }

    /**
     * 获取群发速度
     *
     * @param accessToken accessToken
     * @return 群发速度响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetSpeedResp getSpeed(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/get?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetSpeedResp.class, url, "{}",
            "chinkUtils-mass-speed-get");
    }

    /**
     * 查询群发消息发送状态
     *
     * @param accessToken accessToken
     * @param weChatGetMassMsgStatusReq 请求参数
     * @return 群发状态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetMassMsgStatusResp getMassMsgStatus(String accessToken,
        WeChatGetMassMsgStatusReq weChatGetMassMsgStatusReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/get?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetMassMsgStatusReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetMassMsgStatusResp.class, url, postValue,
            "chinkUtils-mass-status-get");
    }

    /**
     * 预览消息
     *
     * @param accessToken accessToken
     * @param weChatMassPreviewReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp previewMassMsg(String accessToken, WeChatMassPreviewReq weChatMassPreviewReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/preview?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMassPreviewReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mass-preview");
    }

    /**
     * 根据标签群发消息
     *
     * @param accessToken accessToken
     * @param weChatMassSendAllReq 请求参数
     * @return 群发响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMassSendAllResp sendAll(String accessToken, WeChatMassSendAllReq weChatMassSendAllReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/sendall?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMassSendAllReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassSendAllResp.class, url, postValue,
            "chinkUtils-mass-sendall");
    }

    /**
     * 设置群发速度
     *
     * @param accessToken accessToken
     * @param weChatSetSpeedReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setSpeed(String accessToken, WeChatSetSpeedReq weChatSetSpeedReq) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/set?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSetSpeedReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mass-speed-set");
    }

    /**
     * 发送一次性订阅消息
     *
     * @param accessToken accessToken
     * @param weChatTemplateSubscribeReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendTemplateSubscribe(String accessToken,
        WeChatTemplateSubscribeReq weChatTemplateSubscribeReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/template/subscribe?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatTemplateSubscribeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-subscribe-send");
    }

    /**
     * 获取自动回复规则
     *
     * @param accessToken accessToken
     * @return 自动回复规则响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetCurrentAutoreplyInfoResp getCurrentAutoreplyInfo(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/get_current_autoreply_info?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetCurrentAutoreplyInfoResp.class, url,
            "chinkUtils-autoreply-get");
    }
}
