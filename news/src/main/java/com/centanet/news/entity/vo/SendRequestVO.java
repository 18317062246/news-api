package com.centanet.news.entity.vo;

import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/13 10:42
 * 对应C管家接口 https://news.centanet.com/api/SendRequest
 */
@Data
public class SendRequestVO {
    private String cityen;
    private String platform;
    private String source;
    private String houseagent;
    private String url;
}
