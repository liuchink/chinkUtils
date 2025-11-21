package com.liuchink.chinkutils.wechat.mini.uniformmessage;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatMiniSendUniformMessageReq;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatMiniSendUniformMessageResp;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatSendMessageReq;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatSendMessageResp;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 统一消息
 *
 * @author liugang
 * @since 2021/12/28 10:56
 */
public class ChinkWeChatMiniUniformMessageUtils {
    /**
     *
     * 下发统一消息
     *
     * @param accessToken accessToken
     * @param weChatMiniSendUniformMessageReq WeChatMiniSendUniformMessageReq
     *            com.liuchink.hcutils.wechat.mini.uniformmessage.bean.SendResult
     * @author liugang
     * @since 2021/12/28 13:07
     */
    public WeChatMiniSendUniformMessageResp sendUniformMessage(String accessToken,
        WeChatMiniSendUniformMessageReq weChatMiniSendUniformMessageReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url =
            "https://api.weixin.qq.com/cgi-bin/message/wxopen/template/uniform_send?access_token=" + accessToken;
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatMiniSendUniformMessageResp.class, url,
            ChinkFastJson2Utils.toJsonString(weChatMiniSendUniformMessageReq),
            "chinkUtils-wechatMini-sendUniformMessage");
    }

    /**
     *
     * 发送订阅消息
     *
     * @param accessToken accessToken
     * @param weChatMiniSendReq weChatMiniSendReq com.liuchink.hcutils.wechat.mini.uniformmessage.bean.SendResult
     * @author liugang
     * @since 2021/12/28 13:07
     */
    public WeChatSendMessageResp sendMessage(String accessToken, WeChatSendMessageReq weChatMiniSendReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token=" + accessToken;
        return ChinkWeChatMiniSendRequestUtils.sendPostRequest(WeChatSendMessageResp.class, url,
            ChinkFastJson2Utils.toJsonString(weChatMiniSendReq), "chinkUtils-wechatMini-sendMessage");
    }
}
