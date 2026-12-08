package com.liuchink.chinkutils.wechat.passivity;

import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信被动消息回复
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2019/4/25 8:47
 */
@Slf4j
public final class ChinkWeChatPassivityUtils {

    private ChinkWeChatPassivityUtils() {

    }

    /**
     * 被动消息回复
     *
     * @param bean bean
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String writerEvent(Object bean) {
        return ChinkXmlUtils.beanToXml(bean);
    }
}
