package com.liuchink.chinkutils.wechat.fans;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.fans.bean.tag.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/5 15:37
 */
@Slf4j
public class ChinkWeChatTagUtilsTest {
	public static final String accessToken = "63_gUFONRaIsyAiz6idVPd40kY-SSSjT9Cab3andYzvJmawj_VRCzHz5X2yZLoi0vSuumfXSU_3KlXvbdcgqcIGkqgoIra-D9k1OjyADXzd1E_OBw0zSOAmWxx6d6gAONiAAARFE";

	@Test
	public void createTag() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatCreateTag WeChatCreateTag = new WeChatCreateTag();
		WeChatCreateTagName weChatCreateTagName = new WeChatCreateTagName();
		weChatCreateTagName.setName("黑龙江");
		WeChatCreateTag.setTag(weChatCreateTagName);
		final WeChatCreateTagResult WeChatCreateTagResult = ChinkWeChatTagUtils
				.createTag(accessToken, WeChatCreateTag);
		log.info("WeChatCreateTagResult:{}", WeChatCreateTagResult);
	}

	@Test
	public void getTag() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		final WeChatGetTagResult WeChatGetTagResult = ChinkWeChatTagUtils
				.getTag(accessToken);
		log.info("WeChatGetTagResult:{}", WeChatGetTagResult);
	}

	@Test
	public void updateTag() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatUpdateTag weChatUpdateTag = new WeChatUpdateTag();
		WeChatUpdateTagId WeChatUpdateTagId = new WeChatUpdateTagId();
		WeChatUpdateTagId.setId("100");
		WeChatUpdateTagId.setName("哈尔滨123");
		weChatUpdateTag.setTag(WeChatUpdateTagId);
		final WeChatUpdateTagResp weChatUpdateTagResp = ChinkWeChatTagUtils
				.updateTag(accessToken, weChatUpdateTag);
		log.info("WeChatGetTagResult:{}", weChatUpdateTagResp);
	}

	@Test
	public void deleteTag() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatDeleteTag WeChatDeleteTag = new WeChatDeleteTag();
		WeChatDeleteTagId weChatDeleteTagId = new WeChatDeleteTagId();
		weChatDeleteTagId.setId("100");
		WeChatDeleteTag.setTag(weChatDeleteTagId);
		final WeChatDeleteTagResult WeChatDeleteTagResult = ChinkWeChatTagUtils
				.deleteTag(accessToken, WeChatDeleteTag);
		log.info("WeChatGetTagResult:{}", WeChatDeleteTagResult);
	}

	@Test
	public void getTagUserInfo() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatGetTagUserInfo WeChatGetTagUserInfo = new WeChatGetTagUserInfo();
		WeChatGetTagUserInfo.setTagid("101");
		final WeChatGetTagUserInfoResp weChatGetTagUserInfoResp = ChinkWeChatTagUtils
				.getTagUserInfo(accessToken, WeChatGetTagUserInfo);
		log.info("weChatGetTagUserInfoResp:{}", weChatGetTagUserInfoResp);
	}

	@Test
	public void batchTagUserInfo() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatBatchMakeTag weChatBatchMakeTag = new WeChatBatchMakeTag();
		List<String> list = Lists.newArrayList();
		list.add("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
		weChatBatchMakeTag.setOpenidList(list);
		weChatBatchMakeTag.setTagId("101");
		final WeChatBatchMakeTagResult weChatBatchMakeTagResult = ChinkWeChatTagUtils
				.batchTagUserInfo(accessToken, weChatBatchMakeTag);
		log.info("weChatBatchMakeTagResult:{}", weChatBatchMakeTagResult);
	}

	@Test
	public void getIdList() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		final WeChatGetGetIdListResult WeChatGetGetIdListResult = ChinkWeChatTagUtils
				.getIdList(accessToken, "oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
		log.info("WeChatGetGetIdListResult:{}", WeChatGetGetIdListResult);
	}
}