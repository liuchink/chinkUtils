package com.liuchink.chinkutils.wechat.mini.login;

import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatCheckSessionReq;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatMiniJsCode2SessionResp;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatResetUserSessionReq;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatResetUserSessionResp;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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

    /**
     * 检验登录态（默认签名方法 hmac_sha256）
     *
     * @param accessToken accessToken
     * @param openId 用户唯一标识符
     * @param signature 用户登录态签名，hmac_sha256(session_key, "")
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp checkSession(String accessToken, String openId, String signature) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return checkSession(accessToken, openId, signature, "hmac_sha256");
    }

    /**
     * 检验登录态（自定义签名方法）
     *
     * @param accessToken accessToken
     * @param openId 用户唯一标识符
     * @param signature 用户登录态签名
     * @param sigMethod 签名哈希方法，目前只支持 hmac_sha256
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp checkSession(String accessToken, String openId, String signature, String sigMethod)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String encodedOpenId = URLEncoder.encode(openId, StandardCharsets.UTF_8.name());
        String encodedSignature = URLEncoder.encode(signature, StandardCharsets.UTF_8.name());
        String encodedSigMethod = URLEncoder.encode(sigMethod, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/wxa/checksession?access_token=" + accessToken + "&openid="
            + encodedOpenId + "&signature=" + encodedSignature + "&sig_method=" + encodedSigMethod;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommonResp.class, url,
            "chinkUtils-miniprogram-checksession");
    }

    /**
     * 检验登录态（通过请求对象）
     *
     * @param accessToken accessToken
     * @param weChatCheckSessionReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp checkSession(String accessToken, WeChatCheckSessionReq weChatCheckSessionReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String sigMethod = weChatCheckSessionReq.getSigMethod();
        if (sigMethod == null || sigMethod.isEmpty()) {
            sigMethod = "hmac_sha256";
        }
        return checkSession(accessToken, weChatCheckSessionReq.getOpenId(), weChatCheckSessionReq.getSignature(),
            sigMethod);
    }

    /**
     * 重置登录态（默认签名方法 hmac_sha256）
     *
     * @param accessToken accessToken
     * @param openId 用户唯一标识符
     * @param signature 用户登录态签名，hmac_sha256(session_key, "")
     * @return 重置登录态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatResetUserSessionResp resetUserSession(String accessToken, String openId, String signature)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return resetUserSession(accessToken, openId, signature, "hmac_sha256");
    }

    /**
     * 重置登录态（自定义签名方法）
     *
     * @param accessToken accessToken
     * @param openId 用户唯一标识符
     * @param signature 用户登录态签名
     * @param sigMethod 签名哈希方法，目前只支持 hmac_sha256
     * @return 重置登录态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatResetUserSessionResp resetUserSession(String accessToken, String openId, String signature,
        String sigMethod) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String encodedOpenId = URLEncoder.encode(openId, StandardCharsets.UTF_8.name());
        String encodedSignature = URLEncoder.encode(signature, StandardCharsets.UTF_8.name());
        String encodedSigMethod = URLEncoder.encode(sigMethod, StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/wxa/resetusersessionkey?access_token=" + accessToken + "&openid="
            + encodedOpenId + "&signature=" + encodedSignature + "&sig_method=" + encodedSigMethod;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatResetUserSessionResp.class, url,
            "chinkUtils-miniprogram-resetusersession");
    }

    /**
     * 重置登录态（通过请求对象）
     *
     * @param accessToken accessToken
     * @param weChatResetUserSessionReq 请求参数
     * @return 重置登录态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatResetUserSessionResp resetUserSession(String accessToken,
        WeChatResetUserSessionReq weChatResetUserSessionReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String sigMethod = weChatResetUserSessionReq.getSigMethod();
        if (sigMethod == null || sigMethod.isEmpty()) {
            sigMethod = "hmac_sha256";
        }
        return resetUserSession(accessToken, weChatResetUserSessionReq.getOpenId(),
            weChatResetUserSessionReq.getSignature(), sigMethod);
    }

}
