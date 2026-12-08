package com.liuchink.chinkutils.wechat.publish;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.publish.bean.WeChatPublishBatchGeReq;
import com.liuchink.chinkutils.wechat.publish.bean.WeChatPublishBatchGeResp;
import lombok.extern.slf4j.Slf4j;

/**
 * 发布能能力
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2019/4/25 8:47
 */
@Slf4j
public final class ChinkWeChatPublishUtils {

    private ChinkWeChatPublishUtils() {

    }

    public static WeChatPublishBatchGeResp batchget(String accessToken, WeChatPublishBatchGeReq weChatPublishBatchGeReq)
            throws Exception {
        String url = "https://api.weixin.qq.com/cgi-bin/freepublish/batchget?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(weChatPublishBatchGeReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatPublishBatchGeResp.class, url, postValue,
            "chinkUtils-wechat-publish-batchget");
    }

}
