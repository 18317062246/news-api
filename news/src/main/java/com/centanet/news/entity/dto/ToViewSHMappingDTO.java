package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ToViewSHMappingDTO {

    /**
     * 对应文章id
     */
    @JsonProperty("NewID")
    private Integer archivesid;
    /**
     * 对应的上海资讯跳转url
     */
    @JsonProperty("url")
    private String url;

}
