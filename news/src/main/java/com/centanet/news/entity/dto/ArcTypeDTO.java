package com.centanet.news.entity.dto;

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
    private Integer id;
    private String columnsName;
    private String url;
    private String location;
    private Integer topId;
    private List<ArcTypeDTO> childList;


}
