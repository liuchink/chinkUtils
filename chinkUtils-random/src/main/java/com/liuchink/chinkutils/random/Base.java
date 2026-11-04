package com.liuchink.chinkutils.random;

import java.util.concurrent.ThreadLocalRandom;

class Base {
    private static final String BASE_STR = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private Base() {}

    static String toBase62(long id, boolean random) {
        if (id < 0) {
            throw new IllegalArgumentException("id must be non-negative");
        }
        if (random) {
            id = insertRandomBitPer5Bits(id);
        }
        StringBuilder sb = new StringBuilder();
        int targetBase = BASE_STR.length();
        do {
            int i = (int)(id % targetBase);
            sb.append(BASE_STR.charAt(i));
            id /= targetBase;
        } while (id > 0);
        return sb.reverse().toString();
    }

    static long toBase10(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("input must not be empty");
        }
        int srcBase = BASE_STR.length();
        long id = 0L;
        for (int i = 0; i < input.length(); i++) {
            int charIndex = BASE_STR.indexOf(input.charAt(i));
            if (charIndex < 0) {
                throw new IllegalArgumentException("invalid base62 char: " + input.charAt(i));
            }
            id = Math.addExact(Math.multiplyExact(id, srcBase), charIndex);
        }
        return id;
    }

    private static long insertRandomBitPer5Bits(long val) {
        long result = val;
        for (int i = 0; i < 10; i++) {
            int pos = 5 + 5 * i + i;
            long high = result >>> pos;
            if (i > 0 && high == 0) {
                break;
            }
            int randomBit = ThreadLocalRandom.current().nextInt(2);
            long lowMask = (1L << pos) - 1L;
            result = ((high << 1 | randomBit) << pos) | (result & lowMask);
        }
        if (result < 0) {
            throw new IllegalArgumentException("id too large for random base62");
        }
        return result;
    }
}