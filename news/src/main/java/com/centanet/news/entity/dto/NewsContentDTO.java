package com.centanet.news.entity.dto;

import com.centanet.news.entity.DedeNewsRelated;
import lombok.Data;

import java.util.List;

/**
 * 对应接口 https://news.centanet.com/api/getnewscontent
 * @Author: wbdengtt
 * @Date: 2020/7/8 10:54
 * 获取文章详情接口
 */
@Data
public class NewsContentDTO {
    /**
     * 虽然接口没有要求这个id，但是万一以后要呢。还是留着说不定之后要扩展
     */
    private Integer id;
    private String title;
    private Integer pubdate;
    private String body;
    private String redirecturl;
    private String source;
    private String writer;
    private String description;
    private String typename;
    private String typeid;
    private String litpic;
    private String houseAgent;
    private String flag;
    private List<DedeNewsRelated> newsRelated;
    private String ShareTitle;
    private Integer Upper;
    private Integer senddate;
}
