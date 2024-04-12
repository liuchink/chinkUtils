package com.liuchink.chinkutils.wechat.passivity;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.passivity.bean.*;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/2/7 9:49
 */
@Slf4j
public class ChinkWeChatPassivityUtilsTest {

    @Test
    public void test1() {
        // 文本
        WeChatPassivityTextMsg weChatPassivityTextMsg = new WeChatPassivityTextMsg();
        weChatPassivityTextMsg.setFromUserName("fromUser");
        weChatPassivityTextMsg.setToUserName("toUser");
        weChatPassivityTextMsg.setCreateTime("12345678");
        weChatPassivityTextMsg.setContent("内容");
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityTextMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test2() {
        // 图片
        WeChatPassivityImageMsg weChatPassivityTextMsg = new WeChatPassivityImageMsg();
        weChatPassivityTextMsg.setFromUserName("fromUser");
        weChatPassivityTextMsg.setToUserName("toUser");
        weChatPassivityTextMsg.setCreateTime("12345678");
        WeChatPassivityImageMsgImage image = new WeChatPassivityImageMsgImage();
        image.setMediaId("mediaId");
        weChatPassivityTextMsg.setImage(image);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityTextMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test3() {
        // 语音
        WeChatPassivityVoiceMsg weChatPassivityVoiceMsg = new WeChatPassivityVoiceMsg();
        weChatPassivityVoiceMsg.setFromUserName("fromUser");
        weChatPassivityVoiceMsg.setToUserName("toUser");
        weChatPassivityVoiceMsg.setCreateTime("12345678");
        WeChatPassivityVoiceMsgVoice weChatPassivityVoiceMsgVoice = new WeChatPassivityVoiceMsgVoice();
        weChatPassivityVoiceMsgVoice.setMediaId("mediaId");
        weChatPassivityVoiceMsg.setVoice(weChatPassivityVoiceMsgVoice);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityVoiceMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test4() {
        // 视频
        WeChatPassivityVideoMsg weChatPassivityVideoMsg = new WeChatPassivityVideoMsg();
        weChatPassivityVideoMsg.setFromUserName("fromUser");
        weChatPassivityVideoMsg.setToUserName("toUser");
        weChatPassivityVideoMsg.setCreateTime("12345678");
        WeChatPassivityVideoMsgVideo weChatPassivityVideoMsgVideo = new WeChatPassivityVideoMsgVideo();
        weChatPassivityVideoMsgVideo.setMediaId("mediaId");
        weChatPassivityVideoMsgVideo.setTitle("title");
        weChatPassivityVideoMsgVideo.setDescription("description");
        weChatPassivityVideoMsg.setVideo(weChatPassivityVideoMsgVideo);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityVideoMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test5() {
        // 音乐
        WeChatPassivityMusicMsg weChatPassivityVideoMsg = new WeChatPassivityMusicMsg();
        weChatPassivityVideoMsg.setFromUserName("fromUser");
        weChatPassivityVideoMsg.setToUserName("toUser");
        weChatPassivityVideoMsg.setCreateTime("12345678");
        WeChatPassivityMusicMsgMusic weChatPassivityMusicMsgMusic = new WeChatPassivityMusicMsgMusic();
        weChatPassivityMusicMsgMusic.setTitle("title");
        weChatPassivityMusicMsgMusic.setDescription("description");
        weChatPassivityMusicMsgMusic.setMusicUrl("MusicUrl");
        weChatPassivityMusicMsgMusic.setHqmusicUrl("HQMusicUrl");
        weChatPassivityMusicMsgMusic.setThumbMediaId("ThumbMediaId");
        weChatPassivityVideoMsg.setMusic(weChatPassivityMusicMsgMusic);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityVideoMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test6() {
        // 音乐
        WeChatPassivityMusicMsg weChatPassivityVideoMsg = new WeChatPassivityMusicMsg();
        weChatPassivityVideoMsg.setFromUserName("fromUser");
        weChatPassivityVideoMsg.setToUserName("toUser");
        weChatPassivityVideoMsg.setCreateTime("12345678");
        WeChatPassivityMusicMsgMusic weChatPassivityMusicMsgMusic = new WeChatPassivityMusicMsgMusic();
        weChatPassivityMusicMsgMusic.setTitle("title");
        weChatPassivityMusicMsgMusic.setDescription("description");
        weChatPassivityMusicMsgMusic.setMusicUrl("MusicUrl");
        weChatPassivityMusicMsgMusic.setHqmusicUrl("HQMusicUrl");
        weChatPassivityMusicMsgMusic.setThumbMediaId("ThumbMediaId");
        weChatPassivityVideoMsg.setMusic(weChatPassivityMusicMsgMusic);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityVideoMsg);
        log.info("event->【{}】", s);
    }

    @Test
    public void test7() {
        // 图文
        WeChatPassivityMpNewsMsg weChatPassivityMpNewsMsg = new WeChatPassivityMpNewsMsg();
        weChatPassivityMpNewsMsg.setFromUserName("fromUser");
        weChatPassivityMpNewsMsg.setToUserName("toUser");
        weChatPassivityMpNewsMsg.setCreateTime("12345678");
        weChatPassivityMpNewsMsg.setAarticleCount(1);
        WeChatPassivityMpNewsMsgArticles weChatPassivityMpNewsMsgArticles = new WeChatPassivityMpNewsMsgArticles();
        WeChatPassivityMpNewsMsgArticlesItem weChatPassivityMpNewsMsgArticlesItem1 =
            new WeChatPassivityMpNewsMsgArticlesItem();
        weChatPassivityMpNewsMsgArticlesItem1.setTitle("title");
        weChatPassivityMpNewsMsgArticlesItem1.setDescription("description");
        weChatPassivityMpNewsMsgArticlesItem1.setUrl("PicUrl");
        weChatPassivityMpNewsMsgArticlesItem1.setPicUrl("PicUrl");
        WeChatPassivityMpNewsMsgArticlesItem weChatPassivityMpNewsMsgArticlesItem2 =
            new WeChatPassivityMpNewsMsgArticlesItem();
        weChatPassivityMpNewsMsgArticlesItem2.setTitle("title");
        weChatPassivityMpNewsMsgArticlesItem2.setDescription("description");
        weChatPassivityMpNewsMsgArticlesItem2.setUrl("PicUrl");
        weChatPassivityMpNewsMsgArticlesItem2.setPicUrl("PicUrl");
        weChatPassivityMpNewsMsgArticles.getItem().add(weChatPassivityMpNewsMsgArticlesItem1);
        weChatPassivityMpNewsMsgArticles.getItem().add(weChatPassivityMpNewsMsgArticlesItem2);
        weChatPassivityMpNewsMsg.setArticles(weChatPassivityMpNewsMsgArticles);
        final String s = ChinkWeChatPassivityUtils.writerEvent(weChatPassivityMpNewsMsg);
        log.info("event->【{}】", s);
    }
}