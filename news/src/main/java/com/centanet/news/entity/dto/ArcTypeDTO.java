package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 16:30
 */
@Data
public class ArcTypeDTO {
    /**
     * 按照需求方要求我首字母大写。我这里不能准守驼峰式
     */
    @JsonProperty("Id")
    private Integer id;
    @JsonProperty("ColumnsName")
    private String columnsName;
    @JsonProperty("Url")
    private String url;
    @JsonProperty("Location")
    private String location;
    @JsonProperty("TopId")
    private Integer topId;
    @JsonProperty("Iconurl")
    private String iconurl;
    @JsonProperty("Color")
    private String color;
    @JsonProperty("ChildList")
    private List<ArcTypeDTO> childList;



}
