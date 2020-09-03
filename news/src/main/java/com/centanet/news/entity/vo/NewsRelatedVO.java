package com.centanet.news.entity.vo;

import lombok.Data;

@Data
public class NewsRelatedVO {
    /**
     * 城市
     */
    private String cityen;
    /**
     * 平台
     */
    private String platform;
    /**
     * 楼盘id
     */
    private String oid;
    /**
     * 平台
     */
    private String otype;
    private Integer newsid;
    private Integer id;
    private String pubDate1;
}
