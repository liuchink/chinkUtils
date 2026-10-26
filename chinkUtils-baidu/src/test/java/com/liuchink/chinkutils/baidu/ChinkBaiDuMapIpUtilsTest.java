package com.liuchink.chinkutils.baidu;

import com.liuchink.chinkutils.baidu.bean.ip.IpReq;
import com.liuchink.chinkutils.baidu.bean.ip.IpResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2022/2/9 15:57
 */
@Slf4j
public class ChinkBaiDuMapIpUtilsTest {

	@Test
	public void ip() throws Exception {
		IpReq ipReq = new IpReq();
		ipReq.setIp("125.211.166.243");
		ipReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		IpResp ip = ChinkBaiDuMapIpUtils.ip(ipReq);
		log.info("ip->{}", ip);
	}
}