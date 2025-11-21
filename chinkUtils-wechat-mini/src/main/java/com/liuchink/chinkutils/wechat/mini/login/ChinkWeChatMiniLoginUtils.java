package com.liuchink.chinkutils.wechat.mini.login;

import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatMiniJsCode2SessionResp;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

/**
 * 登录凭证校验
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatMiniLoginUtils {

    private ChinkWeChatMiniLoginUtils() {}

    /**
     * 登录凭证校验
     *
     * @param appId appId
     * @param code code
     * @param appSecret appSecret
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @throws IOException IOException
     * @throws InstantiationException InstantiationException
     * @throws IllegalAccessException IllegalAccessException
     * @return com.liuchink.hcutils.wechat.login.bean.JsCode2SessionResp
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniJsCode2SessionResp createJsCode2Session(String appId, String appSecret, String code)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid=" + appId + "&secret=" + appSecret
            + "&js_code=" + code + "&grant_type=authorization_code";
        WeChatMiniJsCode2SessionResp weChatMiniJsCode2SessionResp = ChinkWeChatMiniSendRequestUtils
            .sendGetRequest(WeChatMiniJsCode2SessionResp.class, url, "chinkUtils-wechatMini-createJsCode2Session");
        weChatMiniJsCode2SessionResp.setAddTime(new Date());
        return weChatMiniJsCode2SessionResp;
    }
}
