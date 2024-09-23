package com.liuchink.chinkutils.sms.aliyun.bean;

import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/5/7 9:37
 */
@Data
public class AliyunSmsQuerySendDetailsReq {
    public AliyunSmsQuerySendDetailsReq() {
        this.setSendDate(ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDD));
        this.setCurrentPage(1);
        this.setPageSize(10);
    }

    private String phoneNumber;
    private String bizId;
    private String sendDate;
    private long pageSize;
    private long currentPage;
}
