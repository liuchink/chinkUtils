package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.baidu.bean.ip.IpReq;
import com.liuchink.chinkutils.baidu.bean.ip.IpResp;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/2/9 15:48
 */
@Slf4j
public class ChinkBaiDuMapIpUtils {

    private ChinkBaiDuMapIpUtils() {

    }

    /**
     * 地理编码解析
     *
     * @param ipReq ipReq
     * @return com.liuchink.chinkutils.baidu.map.bean.BaiDuMapResult
     * @author liugang
     * @since 2020/10/27 15:49
     */
    public static IpResp ip(IpReq ipReq) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        StringBuilder url = new StringBuilder("http://api.map.baidu.com/location/ip?");
        for (Map.Entry<String, Object> stringEntry : JSON.parseObject(ChinkFastJson2Utils.toJsonString(ipReq))
            .entrySet()) {
            if (StringUtils.isNotBlank(Convert.toStr(stringEntry.getValue()))) {
                url.append(stringEntry.getKey()).append("=").append(stringEntry.getValue()).append("&");
            }
        }
        String postUrl = CharSequenceUtil.removeSuffix(url, "&");
        log.debug("<chink工具包-百度地图-ip地址定位>：请求报文：【{}】", postUrl);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(postUrl, false);
        IpResp ipResp = new IpResp();
        log.debug("<chink工具包-百度地图-ip地址定位>：应答报文：【{}】", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            ipResp = JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<IpResp>() {});
        } else {
            ipResp.setStatus(httpResponse.getStatus().getCode());
            ipResp.setMessage("网络请求错误");
        }
        return ipResp;
    }
}
