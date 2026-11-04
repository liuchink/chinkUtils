package com.liuchink.chinkutils.random;

import java.security.SecureRandom;
import java.time.LocalDate;

public final class VerifySaleCode {
    private static final char[] DIGITS = {'1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F',
        'G', 'H', 'J', 'K', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    public static final int BEGIN_YEAR = 2019;

    public static final int RANDOM_LEN = 5;

    private static final int RANDOM_BOUND = 1 << (RANDOM_LEN * 5);

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private VerifySaleCode() {}

    public static String genVerifySaleCode() {
        LocalDate localDate = LocalDate.now();
        int yearOffset = localDate.getYear() - BEGIN_YEAR;
        if (yearOffset < 0 || yearOffset >= DIGITS.length) {
            throw new IllegalStateException("year out of range");
        }
        char yearChar = DIGITS[yearOffset];
        String dayOfYearString = toRadix32(localDate.getDayOfYear(), 2);
        String randomCode = genRandomCode();
        StringBuilder verifyCode = new StringBuilder(randomCode);
        verifyCode.insert(1, yearChar);
        verifyCode.insert(3, dayOfYearString.charAt(0));
        verifyCode.insert(5, dayOfYearString.charAt(1));
        return verifyCode.toString();
    }

    private static String genRandomCode() {
        int random = SECURE_RANDOM.nextInt(RANDOM_BOUND);
        return toRadix32(random, RANDOM_LEN);
    }

    private static String toRadix32(int value, int minLen) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.append(DIGITS[value % DIGITS.length]);
            value /= DIGITS.length;
        } while (value > 0);
        while (sb.length() < minLen) {
            sb.append(DIGITS[0]);
        }
        return sb.reverse().toString();
    }
}