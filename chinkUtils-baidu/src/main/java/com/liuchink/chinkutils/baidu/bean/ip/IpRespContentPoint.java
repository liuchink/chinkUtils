package com.liuchink.chinkutils.baidu.bean.ip;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpRespContentPoint implements Serializable {
    private static final long serialVersionUID = -1719761766991035369L;
    private String x;
    private String y;
}
