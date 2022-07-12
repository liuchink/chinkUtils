import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateOperationUtils;
import org.junit.Test;

import java.util.Date;

/**
 * @author : liugang
 * @since 2022/6/27 17:24
 */
public class ChinkDateOperationUtilsTest {

	@Test
	public void test1() {
		String day = "2022-03-31";
		Date date = ChinkDateOperationUtils
				.subtractionMonths(ChinkDateFormatUtils.stringToDate(day,
						ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD), 1);
		System.out.println(ChinkDateFormatUtils.dateToString(date));
	}
}
