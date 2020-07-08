package com.centanet.news.entity.dto;

import com.centanet.news.entity.DedeNewsRelated;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 17:26
 */
@Data
public class ToViewNewsContentDTO {

    @JsonProperty("Title")
    private String title;
    @JsonProperty("PublishDate")
    private Integer pubdate;
    @JsonProperty("Content")
    private String body;
    @JsonProperty("Url")
    private String redirecturl;
    @JsonProperty("Sources")
    private String source;
    @JsonProperty("Writer")
    private String writer;
    @JsonProperty("Description")
    private String description;
    @JsonProperty("Id")
    private Integer id;
    @JsonProperty("Typename")
    private String typename;
    @JsonProperty("TypeId")
    private String typeid;
    @JsonProperty("Litpic")
    private String litpic;
    @JsonProperty("houseAhent")
    private String houseAgent;
    private String flag;
    @JsonProperty("NewsRelated")
    private List<DedeNewsRelated> newsRelated;

    @JsonProperty("id")
    private Integer id2;
    @JsonProperty("typename")
    private String typename2;
    @JsonProperty("Typeid")
    private String typeId2;



}
