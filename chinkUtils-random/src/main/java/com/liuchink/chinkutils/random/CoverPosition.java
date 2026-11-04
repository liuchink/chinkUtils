package com.liuchink.chinkutils.random;

import java.util.concurrent.ThreadLocalRandom;

class CoverPosition {
    private static final char[] ARRAY = new char[] {'q', 'w', 'e', '8', 'a', 's', '2', 'd', 'z', 'x', '9', 'c', '7',
        'p', '5', 'i', 'k', '3', 'm', 'j', 'u', 'f', 'r', '4', 'v', 'y', 'l', 't', 'n', '6', 'b', 'g', 'h'};
    private static final char SEPARATOR = 'o';
    private static final int BIN_LEN = ARRAY.length;

    private CoverPosition() {}

    public static String toSerialCode(long id, int length) {
        if (id < 0) {
            throw new IllegalArgumentException("id must be non-negative");
        }
        if (length <= 0) {
            throw new IllegalArgumentException("length must be positive");
        }
        char[] buf = new char[32];
        int charPos = 32;
        while ((id / BIN_LEN) > 0) {
            int ind = (int)(id % BIN_LEN);
            buf[--charPos] = ARRAY[ind];
            id /= BIN_LEN;
        }
        buf[--charPos] = ARRAY[(int)(id % BIN_LEN)];
        String str = new String(buf, charPos, (32 - charPos));
        if (str.length() < length) {
            StringBuilder sb = new StringBuilder(length);
            sb.append(SEPARATOR);
            int randomCount = length - str.length() - 1;
            for (int i = 0; i < randomCount; i++) {
                sb.append(ARRAY[ThreadLocalRandom.current().nextInt(BIN_LEN)]);
            }
            str += sb;
        }
        return str;
    }
}