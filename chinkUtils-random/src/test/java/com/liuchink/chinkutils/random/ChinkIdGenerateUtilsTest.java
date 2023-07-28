package com.liuchink.chinkutils.random;

import cn.hutool.core.convert.Convert;
import cn.hutool.crypto.SecureUtil;
import org.junit.Test;

import com.liuchink.chinkutils.date.ChinkDateValueUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/2/7 13:13
 */
@Slf4j
public class ChinkIdGenerateUtilsTest {

	@Test
	public void toSerialCodeByConverPosition() throws InterruptedException {
		for (int i = 0; i < 9; i++) {
			Thread.sleep(3000);
			final String s = ChinkIdGenerateUtils.toSerialCodeByConverPosition(
					ChinkDateValueUtils.getTimeStampByMilliSecond(), 6);
			log.info("{}", s);
		}

	}

	@Test
	public void toSerialCodeByBase62() throws InterruptedException {
		for (int i = 0; i < 9; i++) {
			// Thread.sleep(3000);
			final String s = ChinkIdGenerateUtils.toSerialCodeByBase62(
					ChinkDateValueUtils.getTimeStampByMilliSecond(), true);
			log.info("{}", s);
		}
	}

	@Test
	public void toSerialCodeByBase10() throws InterruptedException {
		for (int i = 0; i < 9; i++) {
			Thread.sleep(3000);
			final long s = ChinkIdGenerateUtils.toSerialCodeByBase10(Convert
					.toStr(ChinkDateValueUtils.getTimeStampByMilliSecond()));
			log.info("{}", s);
		}
	}

	@Test
	public void batchNumber() {
	}

	@Test
	public void mixtureOrderId() {
	}

	@Test
	public void testMixtureOrderId() {
	}

	@Test
	public void simpleOrderId() throws InterruptedException {
		for (int i = 0; i < 9; i++) {
			final String s = ChinkIdGenerateUtils.simpleOrderId();
			log.info("{}", s);
		}
	}

	@Test
	public void testSimpleOrderId() {
	}

	@Test
	public void test1() {
		log.info(SecureUtil.md5().digestHex16("QpgFLGyARpb"));
	}
}