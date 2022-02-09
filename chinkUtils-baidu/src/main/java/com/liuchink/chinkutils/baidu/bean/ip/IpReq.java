package com.liuchink.chinkutils.baidu.bean.ip;

import lombok.Data;

import java.io.Serializable;

/**
 * @author liugang
 * @since 2022/2/9 15:47
 */
@Data
public class IpReq implements Serializable {
    private static final long serialVersionUID = -1719761766991035369L;
    private String ip;
    private String ak;
    private String sn;
    private String coor;
}
