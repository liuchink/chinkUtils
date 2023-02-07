package com.liuchink.chinkutils.wechat.even;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import com.liuchink.chinkutils.wechat.even.bean.msg.WeChatTextMsgEvent;

/**
 * @author liugang
 * @since 2023/2/6 16:30
 */
@Slf4j
public class ChinkWeChatEventParseUtilsTest {

	@Test
	public void parseEvent() {
		String xml = "<xml>\n"
				+ "  <ToUserName><![CDATA[toUser]]></ToUserName>\n"
				+ "  <FromUserName><![CDATA[fromUser]]></FromUserName>\n"
				+ "  <CreateTime>1348831860</CreateTime>\n"
				+ "  <MsgType><![CDATA[text]]></MsgType>\n"
				+ "  <Content><![CDATA[this is a test]]></Content>\n"
				+ "  <MsgId>1234567890123456</MsgId>\n"
				+ "  <MsgDataId>xxxx</MsgDataId>\n" + "  <Idx>xxxx</Idx>\n"
				+ "</xml>";
		final WeChatTextMsgEvent weChatTextMsgEvent = ChinkWeChatEventParseUtils
				.parseEvent(xml, WeChatTextMsgEvent.class);
		log.info("WeChatTextMsgEvent->【{}】", weChatTextMsgEvent);
	}
}