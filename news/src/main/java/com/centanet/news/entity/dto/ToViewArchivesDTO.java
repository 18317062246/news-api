package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 8:42
 */
@Data
public class ToViewArchivesDTO {
    /**
     * 文章id
     */
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 来源
     */
    private String source;

    /**
     * 作者
     */
    private String writer;

    /**
     * 时间
     */
    private Integer pubDate;

    /**
     * 简介
     */
    private String description;

    /**
     * 图片地址
     */
    private String litPic;

    /**
     * 点击量
     */
    private Integer click;

    /**
     * 新闻标签
     * 实际要的是个标签列表。需要进行转换
     */
    private List<String> labelList;

    /**
     * 栏目id
     */
    private Integer typeId;

    /**
     * 栏目名称
     */
    private String typename;

    /**
     * 栏目地址，栏目表的数据
     */
    private String typeDir;

    /**
     * 经纪人
     */
    private String houseAgent;

    /**
     * 地址，需要手动拼接 **bj/detail/18682.html(城市/detail/文章id.html)**
     */
    private String filename;

    /**
     * 标题 就是title字段
     */
    @JsonProperty(value = "fulltitle")
    private String fullTitle;
    /**
     * 发布时间 就是上面的pubDate
     */
    @JsonProperty(value = "pubdate")
    private Integer publishDate;

}
