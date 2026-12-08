package com.liuchink.chinkutils.wechat.even;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信事件解析
 *
 * @author liuchink
 * @since 2017/12/26 22:20
 */
@Slf4j
public class ChinkWeChatEventParseUtils {
    private ChinkWeChatEventParseUtils() {}

    /**
     * 微信事件解析
     *
     * @param xml xml
     * @return com.liuchink.chinkutils.wechat.even.bean.TextEvent
     * @author liuchink
     * @since 2019/4/24 22:10
     */
    public static <T extends WeChatBaseEvent> T parseEvent(String xml, Class<T> tClass) {
        return ChinkXmlUtils.xmlToBean(xml, tClass);
    }

}
