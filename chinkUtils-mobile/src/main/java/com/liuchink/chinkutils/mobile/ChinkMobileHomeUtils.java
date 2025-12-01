package com.liuchink.chinkutils.mobile;

import java.util.regex.Pattern;

/**
 * 手机号码归属地
 *
 * @author liugang
 * @since 2020/10/27 16:08 2019/9/2 22:45
 */
public class ChinkMobileHomeUtils {

    private ChinkMobileHomeUtils() {

    }

    /**
     * 校验号码是否为合法的手机号码
     *
     * @param phone 手机号码
     * @return boolean
     * @author liugang
     * @since 2020/10/27 16:08 2019/11/1 10:06
     */
    public static boolean isValidNumber(String phone) {
        String regex = "^((13\\d)|(14\\d)|(15\\d)|(16\\d)|(17\\d)|(18\\d)|(19\\d))\\d{8}$";
        return Pattern.compile(regex).matcher(phone).matches();
    }
}
