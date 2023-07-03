import java.util.Date;

import org.joda.time.DateTime;
import org.junit.Test;

import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateOperationUtils;

/**
 * @author : liugang
 * @since 2022/6/27 17:24
 */
public class ChinkDateUtilsTest {

    @Test
    public void test1() {
        String day = "2022-03-31";
        Date date = ChinkDateOperationUtils.subtractionMonths(
            ChinkDateFormatUtils.stringToDate(day, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD).toDate(), 1);
        System.out.println(ChinkDateFormatUtils.dateToString(date));
    }

    @Test
    public void test2() {
        String day = "2023-06-01 00:12:12";
        DateTime date = ChinkDateFormatUtils.stringToDate(day, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS,
            ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD);
        // System.out.println(date.toDate());
        System.out.println(date.toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS));
    }

    @Test
    public void test3() {
        String day = "2023-06-30 00:12:12";
        DateTime day1 = ChinkDateFormatUtils.stringToDate(day, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS,
            ChinkDateFormatUtils.DATEFORMAT_YYYY_MM);
        DateTime date = ChinkDateFormatUtils.formatDate(day1.toDate(), ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD);
        // System.out.println(date.toDate());
        System.out.println(date.toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS));
    }
}
