package com.liuchink.chinkutils.wechat.menu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import org.junit.Test;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenu;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuButton;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuSubButton;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/2/6 15:49
 */
@Slf4j
public class ChinkWeChatMenuUtilsTest {
	public static final String accessToken = "65_GLvR1EEfhSBYaRZhPUUREDWHk6kUApxCxoG1ovHH8uorLqori339y2Oe8A8gxOe5yIoZ7_17LOwvb9Bu-ZP4OQaXAtHUByb83hor_CxtKuIXQUgpIU2XXjx28AIWJCbAAABOH";

	@Test
	public void createMenu() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		List<WeChatMenuButton> listWeChatMenuButton = Lists.newArrayList();
		WeChatMenuButton weChatMenuButton1 = new WeChatMenuButton();
		weChatMenuButton1.setType("click");
		weChatMenuButton1.setName("今日歌曲");
		weChatMenuButton1.setKey("V1001_TODAY_MUSIC");
		WeChatMenuButton weChatMenuButton2 = new WeChatMenuButton();
		weChatMenuButton2.setName("菜单");
		WeChatMenuSubButton weChatMenuSubButton1 = new WeChatMenuSubButton();
		weChatMenuSubButton1.setType("view");
		weChatMenuSubButton1.setName("搜索");
		weChatMenuSubButton1.setUrl("http://www.soso.com/");
		WeChatMenuSubButton weChatMenuSubButton2 = new WeChatMenuSubButton();
		weChatMenuSubButton2.setType("click");
		weChatMenuSubButton2.setName("赞一下我们");
		weChatMenuSubButton2.setKey("V1001_GOOD");
		weChatMenuButton2.getSubButton().add(weChatMenuSubButton1);
		weChatMenuButton2.getSubButton().add(weChatMenuSubButton2);
		listWeChatMenuButton.add(weChatMenuButton1);
		listWeChatMenuButton.add(weChatMenuButton2);
		final ErrorInfo errorInfo = ChinkWeChatMenuUtils.createMenu(accessToken,
				listWeChatMenuButton);
	}

	@Test
	public void getCurrentSelfMenuInfo() throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		final WeChatMenu weChatMenu = ChinkWeChatMenuUtils
				.getCurrentSelfMenuInfo(accessToken);
		log.info("WeChatMenu->【{}】", weChatMenu);
	}

	@Test
	public void deleteMenu() {
	}

	@Test
	public void createIndividualMenu() {
	}

	@Test
	public void deleteIndividualMenu() {
	}

	@Test
	public void testIndividualMenu() {
	}
}