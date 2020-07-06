package com.centanet.news.entity.dto;

import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 16:30
 */
@Data
public class ArcTypeDTO {
    private Integer id;
    private String columnsName;
    private String url;
    private String location;
    private Integer topiId;
    // private String ChildList 这个有点复杂，先放着
}
