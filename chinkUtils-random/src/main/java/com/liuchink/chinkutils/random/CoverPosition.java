package com.liuchink.chinkutils.random;

import java.util.Random;

/**
 * 补位算法
 *
 * @author liugang
 * @since 2019/3/8 23:38
 */
class CoverPosition {
    /*
     * 生成器，算法原理：1) 获取id: 11277382) 使用自定义进制转为：gpm6 3) 转为字符串，并在后面加'o'字符：gpm6o
     * 4）在后面随机产生若干个随机数字字符：gpm6o7
     * 转为自定义进制后就不会出现o这个字符，然后在后面加个'o'，这样就能确定唯一性。最后在后面产生一些随机字符进行补全。
     */
    /**
     * 自定义进制(0,1没有加入,容易与o,l混淆)
     */
    private static final char[] ARRAY = new char[] {'q', 'w', 'e', '8', 'a', 's', '2', 'd', 'z', 'x', '9', 'c', '7',
        'p', '5', 'i', 'k', '3', 'm', 'j', 'u', 'f', 'r', '4', 'v', 'y', 'l', 't', 'n', '6', 'b', 'g', 'h'};
    /**
     * 不能与自定义进制有重复
     */
    private static final char SEPARATOR = 'o';
    /**
     * 进制长度
     */
    private static final int BIN_LEN = ARRAY.length;
    private static final Random RANDOM = new Random();

    private CoverPosition() {

    }

    /**
     * 根据ID生成指定位数字符串
     *
     * @param id id
     * @param length length
     * @return java.lang.String
     * @author liugang
     * @since 2017-05-17 15:59
     */

    public static synchronized String toSerialCode(long id, int length) {
        char[] buf = new char[32];
        int charPos = 32;
        while ((id / BIN_LEN) > 0) {
            int ind = (int)(id % BIN_LEN);
            buf[--charPos] = ARRAY[ind];
            id /= BIN_LEN;
        }
        buf[--charPos] = ARRAY[(int)(id % BIN_LEN)];
        String str = new String(buf, charPos, (32 - charPos));
        // 不够长度的自动随机补全
        if (str.length() < length) {
            StringBuilder sb = new StringBuilder();
            sb.append(SEPARATOR);

            for (int i = 1; i < length - str.length(); i++) {
                sb.append(ARRAY[RANDOM.nextInt(BIN_LEN)]);
            }
            str += sb.toString();
        }
        return str;
    }
}
