package com.liuchink.chinkutils.wechat.pay.v3;

import com.wechat.pay.java.core.notification.NotificationConfig;
import com.wechat.pay.java.core.notification.NotificationParser;
import com.wechat.pay.java.core.notification.RequestParam;

/**
 * @author liugang
 * @since 2025/1/3 23:34
 */
public class ChinkWeChatPayNotificationUtils {
    private ChinkWeChatPayNotificationUtils() {}

    /**
     *
     * 支付回调验签解密
     *
     * @param notificationConfig notificationConfig
     * @param requestParam requestParam
     * @param tClass tClass
     *
     * @return org.apache.poi.ss.formula.functions.T
     * @author liugang
     * @since 2026/11/4 16:57
     */
    public static <T> T parse(NotificationConfig notificationConfig, RequestParam requestParam, Class<T> tClass) {
        NotificationParser notificationParser = new NotificationParser(notificationConfig);
        return notificationParser.parse(requestParam, tClass);
    }
}
