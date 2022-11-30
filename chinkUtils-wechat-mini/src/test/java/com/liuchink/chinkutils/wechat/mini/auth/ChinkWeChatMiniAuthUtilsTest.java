package com.liuchink.chinkutils.wechat.mini.auth;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.mini.auth.bean.GetPluginOpenPidResult;
import com.liuchink.chinkutils.wechat.mini.auth.bean.GetUserPhoneNumberResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/11/28 10:38
 */
@Slf4j
public class ChinkWeChatMiniAuthUtilsTest {
	private static final String accessToken = "63_GhBek4NQ0OSeFZziZYEYs8RkS423MNkk-AHiOYDr4fCzAnyd0CiSAdZDgPjfeuD7a67G35wYT6kReicsEWAJNb8lmMdZCA8j8LFh5cKxVlgN2GHE25ZZv2xRTgUNCChAAAYNN";
	private static final String code = "10eeaffb94c2a4490a139a4cc608fb7e6026b8230a76d2075fc05d199f08af24";

	@Test
	public void getPluginOpenPidResult() throws NoSuchAlgorithmException,
			IOException, KeyManagementException, IllegalAccessException,
			InstantiationException {
		final GetPluginOpenPidResult pluginOpenPidResult = ChinkWeChatMiniAuthUtils
				.getPluginOpenPidResult(accessToken, code);
		log.info("getPluginOpenPidResult:{}", pluginOpenPidResult);
	}

	@Test
	public void getUserPhoneNumber() throws NoSuchAlgorithmException,
			IOException, KeyManagementException, IllegalAccessException,
			InstantiationException {
		final GetUserPhoneNumberResult getUserPhoneNumberResult = ChinkWeChatMiniAuthUtils
				.getUserPhoneNumber(accessToken, code);
		log.info("getUserPhoneNumberResult:{}", getUserPhoneNumberResult);
	}
}
