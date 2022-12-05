package com.centanet.news.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 8:42
 * https://news.centanet.com/api/getnewslist
 * 文章列表接口返回字段
 */
@Data
public class ToViewArchivesDTO {
    /**
     * 文章id
     */
    @JsonProperty("ID")
    private Integer id;

    /**
     * 标题
     */
    @JsonProperty("Title")
    private String title;

    /**
     * 来源
     */
    @JsonProperty("Source")
    private String source;

    /**
     * 作者
     */
    @JsonProperty("Writer")
    private String writer;

    /**
     * 时间
     */
    @JsonProperty("PublishDate")
    private String pubDate1;

    /**
     * 简介
     */
    @JsonProperty("Description")
    private String description;

    /**
     * 图片地址
     */
    @JsonProperty("LitPic")
    private String litPic;

    /**
     * 点击量
     */
    @JsonProperty("Click")
    private Integer click;

    /**
     * 新闻标签
     * 实际要的是个标签列表。需要进行转换
     */
    @JsonProperty("LabelList")
    private List<LabelListDTO> labelList;
    /**
     * 栏目名称
     */
    @JsonProperty("TypeName")
    private String typename;

    /**
     * 栏目地址，栏目表的数据
     */
    @JsonProperty("TypeDir")
    private String typeDir;

    /**
     * 栏目id
     */
    @JsonProperty("TypeID")
    private Integer typeId;

    /**
     * 经纪人
     */
    @JsonProperty("HouseAgent")
    private String houseAgent;

    /**
     * 地址，需要手动拼接 **bj/detail/18682.html(城市/detail/文章id.html)**
     */
    @JsonProperty("filename")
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
    private String publishDate2;
    /**
     *加域名的完整地址
     */
    @JsonProperty("fieldname")
    private String fieldname;
    /**
     * 更新时间
     */
    @JsonProperty(value = "senddate")
    private String senddate;
    /**
     * 分享小标题
     */
    @JsonProperty("ShareTitle")
    private String ShareTitle;


}
