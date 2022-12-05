package com.centanet.news.entity.dto;

import com.centanet.news.entity.DedeNewsRelated;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 17:26
 * 对应接口 https://news.centanet.com/api/getnewscontent
 * 获取文章详情接口
 */
@Data
public class ToViewNewsContentDTO {

    @JsonProperty("Content")
    private String body;
    @JsonProperty("Url")
    private String redirecturl;
    @JsonProperty("Title")
    private String title;
    @JsonProperty("PublishDate")
    private String pubDate;
    @JsonProperty("SenddateTime")
    private String senddate;
    @JsonProperty("Sources")
    private String source;
    @JsonProperty("Write")
    private String writer;
    @JsonProperty("Description")
    private String description;
    @JsonProperty("LitPic")
    private String litpic;
    @JsonProperty("HouseAgent")
    private String houseAgent;
    @JsonProperty("id")
    private Integer id;
    @JsonProperty("Typename")
    private String typename;
    @JsonProperty("Typeid")
    private Integer typeid2;
    @JsonProperty("flag")
    private String flag;
    @JsonProperty("NewsRelated")
    private List<DedeNewsRelated> newsRelated;
    @JsonProperty("ShareTitle")
    private String ShareTitle;
    @JsonProperty("Upper")
    private Integer Upper;



}
