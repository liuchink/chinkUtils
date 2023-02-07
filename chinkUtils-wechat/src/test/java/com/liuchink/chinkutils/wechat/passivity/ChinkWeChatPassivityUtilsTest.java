package com.liuchink.chinkutils.wechat.passivity;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.passivity.bean.WeChatPassivityImageMsg;
import com.liuchink.chinkutils.wechat.passivity.bean.WeChatPassivityImageMsgImage;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/2/7 9:49
 */
@Slf4j
public class ChinkWeChatPassivityUtilsTest {

	@Test
	public void writerEvent() {
		WeChatPassivityImageMsg weChatPassivityTextMsg = new WeChatPassivityImageMsg();
		weChatPassivityTextMsg.setFromUserName("fromUser");
		weChatPassivityTextMsg.setToUserName("toUser");
		weChatPassivityTextMsg.setCreateTime("12345678");
		WeChatPassivityImageMsgImage image = new WeChatPassivityImageMsgImage();
		image.setMediaId("mediaId");
		weChatPassivityTextMsg.setImage(image);
		final String s = ChinkWeChatPassivityUtils
				.writerEvent(weChatPassivityTextMsg);
		log.info("event->【{}】", s);
	}
}