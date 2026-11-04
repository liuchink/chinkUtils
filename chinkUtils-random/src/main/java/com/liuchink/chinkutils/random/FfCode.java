package com.liuchink.chinkutils.random;

public final class FfCode {
    private static final char[] FIX_STR = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q',
        'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p',
        'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '2', '3', '4', '5', '6', '7', '8', '9'};

    private FfCode() {}

    private static String ffToStr(long i) {
        StringBuilder sb = new StringBuilder();
        while (i >= 55) {
            long a = i % 55;
            i /= 55;
            sb.append(FIX_STR[(int)a]);
        }
        sb.append(FIX_STR[(int)i]);
        return sb.reverse().toString();
    }

    public static String generateCode(long uid) {
        if (uid < 0) {
            throw new IllegalArgumentException("uid must be non-negative");
        }
        return ffToStr(uid);
    }
}