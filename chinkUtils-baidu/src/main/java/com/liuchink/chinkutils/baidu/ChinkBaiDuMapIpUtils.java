package com.liuchink.chinkutils.baidu;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.text.CharSequenceUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.liuchink.chinkutils.baidu.bean.ip.IpReq;
import com.liuchink.chinkutils.baidu.bean.ip.IpResp;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * @author liugang
 * @since 2022/2/9 15:48
 */
@Slf4j
public class ChinkBaiDuMapIpUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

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
        log.debug("chinkUtils-baiduMap-ip-req：{}", postUrl);
        HttpResponse httpResponse = CHINK_OKHTTP_V2_UTILS.doHttpGet(postUrl, false);
        IpResp ipResp = new IpResp();
        log.debug("chinkUtils-baiduMap-ip-resp：{}", httpResponse.getResult().getBody());
        if (httpResponse.getStatus().getCode() == 200) {
            ipResp = JSON.parseObject(httpResponse.getResult().getBody(), new TypeReference<IpResp>() {});
        } else {
            ipResp.setStatus(httpResponse.getStatus().getCode());
            ipResp.setMessage("网络请求错误");
        }
        return ipResp;
    }
}
