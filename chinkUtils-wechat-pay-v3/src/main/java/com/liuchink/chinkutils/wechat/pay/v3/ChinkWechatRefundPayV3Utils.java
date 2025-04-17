package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.exception.ServiceException;
import com.wechat.pay.java.service.refund.RefundService;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.refund.model.QueryByOutRefundNoRequest;
import com.wechat.pay.java.service.refund.model.Refund;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2025/1/13 16:11
 */
@Slf4j
public class ChinkWechatRefundPayV3Utils {

    /**
     *
     * 退款申请
     *
     * @param config config
     * @param createRequest createRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.refund.model.Refund>
     * @author liugang
     * @since 2025/1/13 17:19
     */
    public WechatPayV3Resp<Refund> refundCreate(Config config, CreateRequest createRequest) {
        WechatPayV3Resp<Refund> resp = new WechatPayV3Resp<>();
        RefundService refundService = new RefundService.Builder().config(config).build();
        try {
            log.debug("wechat-refundCreate-req:{}", ChinkFastJson2Utils.toJsonString(createRequest));
            final Refund refund = refundService.create(createRequest);
            resp.setResult(refund);
            log.debug("wechat-refundCreate-resp:{}", ChinkFastJson2Utils.toJsonString(refund));
        } catch (ServiceException exception) {
            log.debug("wechat-refundCreate-resp:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }

    /**
     *
     * 退款查询
     *
     * @param config config
     * @param queryByOutRefundNoRequest createRequest
     *
     * @return com.liuchink.chinkutils.wechat.pay.v3.bean.WechatV3Resp<com.wechat.pay.java.service.refund.model.Refund>
     * @author liugang
     * @since 2025/1/13 17:19
     */
    public WechatPayV3Resp<Refund> queryByOutRefundNo(Config config,
        QueryByOutRefundNoRequest queryByOutRefundNoRequest) {
        WechatPayV3Resp<Refund> resp = new WechatPayV3Resp<>();
        RefundService refundService = new RefundService.Builder().config(config).build();
        try {
            log.debug("wechat-queryByOutRefundNo-req:{}", ChinkFastJson2Utils.toJsonString(queryByOutRefundNoRequest));
            final Refund refund = refundService.queryByOutRefundNo(queryByOutRefundNoRequest);
            resp.setResult(refund);
            log.debug("wechat-queryByOutRefundNo-resp:{}", ChinkFastJson2Utils.toJsonString(refund));
        } catch (ServiceException exception) {
            log.debug("wechat-queryByOutRefundNo-resp:{}", exception);
            resp.setErrorCode(exception.getErrorCode());
            resp.setErrorMessage(exception.getErrorMessage());
        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
            resp.setErrorCode("500");
            resp.setErrorMessage(exception.getMessage());
        }
        return resp;
    }
}
