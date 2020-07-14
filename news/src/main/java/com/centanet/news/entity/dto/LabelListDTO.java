package com.centanet.news.entity.dto;

import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/14 17:16
 * 用于接口https://news.centanet.com/api/getnewslis
 */
@Data
public class LabelListDTO {
    private String title;
    private String url;
}
