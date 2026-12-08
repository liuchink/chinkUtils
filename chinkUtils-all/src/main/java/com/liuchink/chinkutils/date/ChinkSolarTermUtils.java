package com.liuchink.chinkutils.date;

import cn.hutool.core.date.DateTime;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/**
 * 24节气
 *
 * @author liuchink
 * @since 2023/2/20 16:36
 */
public class ChinkSolarTermUtils {

    private static final long[] S_TERM_INFO =
        new long[] {0, 21208, 42467, 63836, 85337, 107014, 128867, 150921, 173149, 195551, 218072, 240693, 263343,
            285989, 308563, 331033, 353350, 375494, 397447, 419210, 440795, 462224, 483532, 504758};

    private static final String[] SOLAR_TERM = new String[] {"小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满",
        "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至"};

    /** 已知经验公式偏差修正：{年份, 节气索引(0~23), 偏移天数} */
    private static final int[][] SPECIAL_OFFSETS =
        {{2026, 3, -1}, {2084, 5, 1}, {2008, 9, 1}, {1902, 10, 1}, {1928, 11, 1}, {1925, 12, 1}, {2016, 12, 1},
            {1922, 13, 1}, {2002, 14, 1}, {1927, 16, 1}, {1942, 17, 1}, {2089, 18, 1}, {2089, 20, 1}, {1978, 21, 1},
            {1954, 22, 1}, {1918, 23, -1}, {2021, 23, -1}, {1982, 0, 1}, {2019, 0, -1}, {2082, 1, 1}};

    private static final TimeZone ZONE = TimeZone.getTimeZone("Asia/Shanghai");

    private static final long BASE_MILLIS;

    static {
        Calendar cal = Calendar.getInstance(ZONE);
        cal.clear();
        cal.set(1900, Calendar.JANUARY, 6, 2, 5, 0);
        BASE_MILLIS = cal.getTimeInMillis();
    }

    private ChinkSolarTermUtils() {}

    /** 获取给定日期所处的节气，非节气返回空字符串 */
    public static String getSolarTerm(Date date) {
        if (date == null) {
            return "";
        }
        DateTime dt = new DateTime(date);
        return getSolarTerm(dt.year(), dt.monthBaseOne(), dt.dayOfMonth());
    }

    /** 获取给定日期所处的节气，非节气返回空字符串（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static String getSolarTerm(String date) {
        if (date == null) {
            return "";
        }
        return getSolarTerm(new DateTime(date));
    }

    /** 获取给定年月日所处的节气，非节气或年份超出 1900-2100 返回空字符串 */
    public static String getSolarTerm(int y, int m, int d) {
        if (y < 1900 || y > 2100 || m < 1 || m > 12 || d < 1 || d > 31) {
            return "";
        }
        int n1 = (m - 1) * 2;
        int n2 = n1 + 1;
        if (d == sTerm(y, n1)) {
            return SOLAR_TERM[n1];
        }
        if (d == sTerm(y, n2)) {
            return SOLAR_TERM[n2];
        }
        return "";
    }

    private static int sTerm(int y, int n) {
        long millis = (long)(31556925974.7 * (y - 1900) + S_TERM_INFO[n] * 60000L) + BASE_MILLIS;
        Calendar cal = Calendar.getInstance(ZONE);
        cal.setTimeInMillis(millis);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        for (int[] offset : SPECIAL_OFFSETS) {
            if (offset[0] == y && offset[1] == n) {
                return day + offset[2];
            }
        }
        return day;
    }
}