package com.liuchink.chinkutils.wechat.mini.qrcode;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;

import org.bouncycastle.util.encoders.Base64;

import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.*;

import cn.hutool.core.img.ImgUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2019/7/30 11:50
 */
@Slf4j
public class ChinkWeChatMiniQrCodeUtils {

    private ChinkWeChatMiniQrCodeUtils() {

    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniGetQrCodeReq getQrCodeReq
     * @return void
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniGetQrCodeResp getQrCode(String accessToken, WeChatMiniGetQrCodeReq weChatMiniGetQrCodeReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        return getQrCode(accessToken, weChatMiniGetQrCodeReq, null);
    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniGetQrCodeReq getQrCodeReq
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return void
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniGetQrCodeResp getQrCode(String accessToken, WeChatMiniGetQrCodeReq weChatMiniGetQrCodeReq,
        File file) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String url = "https://api.weixin.qq.com/wxa/getwxacode?access_token=" + accessToken;
        if (weChatMiniGetQrCodeReq.getLineColor().isEmpty()) {
            Map<String, Integer> map = Maps.newHashMap();
            map.put("r", 0);
            map.put("g", 0);
            map.put("b", 0);
            weChatMiniGetQrCodeReq.setLineColor(map);
        }
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniGetQrCodeReq);
        log.debug("chinkUtils-wechatMini-getQrCode-req：{}", postValue);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, postValue, true);
        String resultStr = new String(httpResponse.getResult().getBodyByte());
        WeChatMiniGetQrCodeResp weChatMiniGetQrCodeResp = new WeChatMiniGetQrCodeResp();
        try {
            ErrorInfo errorInfo = JSON.parseObject(resultStr, ErrorInfo.class);
            if (!WeChatConstant.SUCCESS_STRING_0.equalsIgnoreCase(errorInfo.getErrCode())) {
                weChatMiniGetQrCodeResp.getErrorInfo().setErrCode(errorInfo.getErrCode());
                weChatMiniGetQrCodeResp.getErrorInfo().setErrMsg(errorInfo.getErrMsg());
                log.debug("chinkUtils-wechatMini-getQrCode-resp：{}", resultStr);
                return weChatMiniGetQrCodeResp;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        log.debug("chinkUtils-wechatMini-getQrCode-resp：请求成功");
        weChatMiniGetQrCodeResp.setQrStr(httpResponse.getResult().getBodyByte());
        weChatMiniGetQrCodeResp.setQrStrBase64(new String(Base64.encode(weChatMiniGetQrCodeResp.getQrStr())));
        if (file != null) {
            ImgUtil.write(ImgUtil.toImage(weChatMiniGetQrCodeResp.getQrStr()), file);
            weChatMiniGetQrCodeResp.setFile(file);
        }
        return weChatMiniGetQrCodeResp;
    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniGetUnlimitedQrCodeReq getUnlimitedQrCodeReq
     * @return void
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniGetUnlimitedQrCodeResp getUnlimitedQrCode(String accessToken,
        WeChatMiniGetUnlimitedQrCodeReq weChatMiniGetUnlimitedQrCodeReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        return getUnlimitedQrCode(accessToken, weChatMiniGetUnlimitedQrCodeReq, null);
    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniGetUnlimitedQrCodeReq getUnlimitedQrCodeReq
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return void
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniGetUnlimitedQrCodeResp getUnlimitedQrCode(String accessToken,
        WeChatMiniGetUnlimitedQrCodeReq weChatMiniGetUnlimitedQrCodeReq, File file)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String url = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=" + accessToken;
        if (weChatMiniGetUnlimitedQrCodeReq.getLineColor().isEmpty()) {
            Map<String, Integer> map = Maps.newHashMap();
            map.put("r", 0);
            map.put("g", 0);
            map.put("b", 0);
            weChatMiniGetUnlimitedQrCodeReq.setLineColor(map);
        }
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniGetUnlimitedQrCodeReq);
        log.debug("chinkUtils-wechatMini-getUnlimitedQrCode-req：{}", postValue);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, postValue, true);
        String resultStr = new String(httpResponse.getResult().getBodyByte());
        WeChatMiniGetUnlimitedQrCodeResp weChatMiniGetUnlimitedQrCodeResp = new WeChatMiniGetUnlimitedQrCodeResp();
        try {
            ErrorInfo errorInfo = JSON.parseObject(resultStr, ErrorInfo.class);
            if (!WeChatConstant.SUCCESS_STRING_0.equalsIgnoreCase(errorInfo.getErrCode())) {
                weChatMiniGetUnlimitedQrCodeResp.getErrorInfo().setErrCode(errorInfo.getErrCode());
                weChatMiniGetUnlimitedQrCodeResp.getErrorInfo().setErrMsg(errorInfo.getErrMsg());
                log.debug("chinkUtils-wechatMini-getUnlimitedQrCode-resp：{}", resultStr);
                return weChatMiniGetUnlimitedQrCodeResp;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        log.debug("chinkUtils-wechatMini-getUnlimitedQrCode-resp：请求成功");
        weChatMiniGetUnlimitedQrCodeResp.setQrStr(httpResponse.getResult().getBodyByte());
        weChatMiniGetUnlimitedQrCodeResp
            .setQrStrBase64(new String(Base64.encode(weChatMiniGetUnlimitedQrCodeResp.getQrStr())));
        if (file != null) {
            ImgUtil.write(ImgUtil.toImage(weChatMiniGetUnlimitedQrCodeResp.getQrStr()), file);
            weChatMiniGetUnlimitedQrCodeResp.setFile(file);
        }
        return weChatMiniGetUnlimitedQrCodeResp;
    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniCreateQrCodeReq createQrCodeReq
     * @return void
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniCreateQrCodeResp createQrCode(String accessToken,
        WeChatMiniCreateQrCodeReq weChatMiniCreateQrCodeReq)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        return createQrCode(accessToken, weChatMiniCreateQrCodeReq, null);
    }

    /**
     * 小程序二维码
     *
     * @param accessToken accessToken
     * @param weChatMiniCreateQrCodeReq getUnlimitedQrCodeReq
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws IOException IOException
     * @throws KeyManagementException KeyManagementException
     * @return void
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static WeChatMiniCreateQrCodeResp createQrCode(String accessToken,
        WeChatMiniCreateQrCodeReq weChatMiniCreateQrCodeReq, File file)
        throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String url = "https://api.weixin.qq.com/cgi-bin/wxaapp/createwxaqrcode?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniCreateQrCodeReq);
        log.debug("chinkUtils-wechatMini-createQrCode-req：{}", postValue);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpPost(url, postValue, true);
        String resultStr = new String(httpResponse.getResult().getBodyByte());
        WeChatMiniCreateQrCodeResp weChatMiniCreateQrCodeResp = new WeChatMiniCreateQrCodeResp();
        try {
            ErrorInfo errorInfo = JSON.parseObject(resultStr, ErrorInfo.class);
            if (!WeChatConstant.SUCCESS_STRING_0.equalsIgnoreCase(errorInfo.getErrCode())) {
                weChatMiniCreateQrCodeResp.getErrorInfo().setErrCode(errorInfo.getErrCode());
                weChatMiniCreateQrCodeResp.getErrorInfo().setErrMsg(errorInfo.getErrMsg());
                log.debug("chinkUtils-wechatMini-createQrCode-resp：{}", resultStr);
                return weChatMiniCreateQrCodeResp;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        log.debug("chinkUtils-wechatMini-createQrCode-resp：请求成功");
        weChatMiniCreateQrCodeResp.setQrStr(httpResponse.getResult().getBodyByte());
        weChatMiniCreateQrCodeResp.setQrStrBase64(new String(Base64.encode(weChatMiniCreateQrCodeResp.getQrStr())));
        if (file != null) {
            ImgUtil.write(ImgUtil.toImage(weChatMiniCreateQrCodeResp.getQrStr()), file);
            weChatMiniCreateQrCodeResp.setFile(file);
        }
        return weChatMiniCreateQrCodeResp;
    }
}
