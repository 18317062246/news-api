package com.centanet.news.entity.vo;

import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 14:09
 * 应用用于接口 https://news.centanet.com/api/NewsAddToVisit
 */
@Data
public class ViewHistoryVO {
    private String platform;
    private String cityen;
    private Integer newsid;
    private String url;
    private String referer;
}
