package com.liuchink.chinkutils.date;

import cn.hutool.core.date.DateTime;

import java.util.Calendar;
import java.util.Date;

/**
 * 24节气
 *
 * @author liugang
 * @since 2023/2/20 16:36
 */
public class ChinkSolarTermUtils {

    private static final long[] S_TERM_INFO =
        new long[] {0, 21208, 42467, 63836, 85337, 107014, 128867, 150921, 173149, 195551, 218072, 240693, 263343,
            285989, 308563, 331033, 353350, 375494, 397447, 419210, 440795, 462224, 483532, 504758};

    private static final String[] SOLAR_TERM = new String[] {"小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满",
        "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至"};

    private ChinkSolarTermUtils() {}

    /**
     *
     * 24节气
     *
     * @param date date
     *
     * @return java.lang.String
     * @author liugang
     * @since 2023/2/20 16:40
     */
    public static String getSoralTerm(Date date) {
        int y = ChinkDateValueUtils.getYear(date);
        int m = ChinkDateValueUtils.getMonthOfYear(date);
        int d = ChinkDateValueUtils.getDayOfMonth(date);
        return getSoralTerm(y, m, d);
    }

    public static String getSoralTerm(String date) {
        return getSoralTerm(new DateTime(date));
    }

    /**
     *
     * 24节气
     *
     * @param y y
     * @param m m
     * @param d d
     *
     * @return java.lang.String
     * @author liugang
     * @since 2023/2/20 16:40
     */
    public static String getSoralTerm(int y, int m, int d) {
        String solarTerms;
        if (d == sTerm(y, (m - 1) * 2)) {
            solarTerms = SOLAR_TERM[(m - 1) * 2];
        } else if (d == sTerm(y, (m - 1) * 2 + 1)) {
            solarTerms = SOLAR_TERM[(m - 1) * 2 + 1];
        } else {
            solarTerms = "";
        }
        return solarTerms;
    }

    private static int sTerm(int y, int n) {
        Calendar cal = Calendar.getInstance();
        cal.set(1900, Calendar.JANUARY, 6, 2, 5, 0);
        long temp = cal.getTime().getTime();
        cal.setTime(new Date((long)((31556925974.7 * (y - 1900) + S_TERM_INFO[n] * 60000L) + temp)));

        return cal.get(Calendar.DAY_OF_MONTH);
    }
}
