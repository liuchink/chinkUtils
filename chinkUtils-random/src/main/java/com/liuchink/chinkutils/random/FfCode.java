package com.liuchink.chinkutils.random;


/**
 * @author liugang
 * @since 2023/7/28 9:56
 */
public class FfCode {
    private static final char[] FIX_STR = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M',
            'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n',
            'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
            '2', '3', '4', '5', '6', '7', '8', '9'};

    private static final String STR = new String(FIX_STR);

    private static String ffToStr(long i) {
        StringBuilder sb = new StringBuilder();
        //55进制
        while (i >= 55) {
            long a = i % 55;
            i /= 55;
            sb.append(FIX_STR[Math.toIntExact(a)]);
        }
        sb.append(FIX_STR[Math.toIntExact(i)]);
        return sb.reverse().toString();
    }

    private static long strToFf(String str) {
        long r = 0L;
        char[] chars = str.toCharArray();
        for (int i = chars.length - 1, j = 0; i >= 0; i--, j++) {
            r += (long) (STR.indexOf(chars[i]) * Math.pow(55, j));
        }
        return r;
    }

    /**
     * 码的方法
     */
    public static String generateCode(long uid) {
        return ffToStr(uid);
    }

}
