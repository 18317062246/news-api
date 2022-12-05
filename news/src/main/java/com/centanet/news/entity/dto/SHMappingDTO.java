package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
@Data
public class SHMappingDTO  implements Serializable {

    /**
     * 对应文章id
     */
    private Integer archivesid;
    /**
     * 对应的上海资讯跳转url
     */
    private String url;

}
