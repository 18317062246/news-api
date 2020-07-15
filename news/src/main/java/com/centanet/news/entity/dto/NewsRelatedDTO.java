package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/13 8:58
 */
@Data
public class NewsRelatedDTO {

    @JsonProperty("Id")
    private Integer id;

    @JsonProperty("newsid")

    private Integer newsId;

    @JsonProperty("oid")

    private String oId;

    @JsonProperty("otype")

    private String oType;

    @JsonProperty("pubdate")
    /**
     * 对应发布时间戳，但是要求我用String型的，所以我改个名字
     */
    private String pubDate1;
}
