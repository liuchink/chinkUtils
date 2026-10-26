package com.liuchink.chinkutils.wechat.pay.orderquery;

import cn.hutool.core.util.IdUtil;
import com.liuchink.chinkutils.wechat.pay.orderquery.bean.WeChatOrderQuery;
import com.liuchink.chinkutils.wechat.pay.orderquery.bean.WeChatOrderQueryResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2025/1/13 13:33
 */
@Slf4j
public class ChinkWeChatJsApiOrderQueryUtilsTest {

    @Test
    public void test1() throws Exception {
        WeChatOrderQuery weChatOrderQuery = new WeChatOrderQuery();
        weChatOrderQuery.setAppId("wx33ec159fb28fd872");
        weChatOrderQuery.setMchId("1703918086");
        weChatOrderQuery.setNonceStr(IdUtil.simpleUUID());
        weChatOrderQuery.setOutTradeNo(IdUtil.simpleUUID());
        weChatOrderQuery.setSignType("HMAC-SHA256");
        final WeChatOrderQueryResp weChatOrderQueryResp =
            ChinkWeChatJsApiOrderQueryUtils.query(weChatOrderQuery, "PuJiHuaTang202588888888888888888");
        log.info("微信订单查询结果：{}", weChatOrderQueryResp);
    }
}