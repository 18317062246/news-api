package com.centanet.news.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 14:10
 * 为接口 https://news.centanet.com/api/getnewslist 服务
 */
@Data
public class ArchivesDTO implements Serializable {
    private static final long serialVersionUID=5L;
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
    private String litpic;

    /**
     * 点击量
     */
    private Integer click;

    /**
     * 新闻标签
     */
    private String label;

    /**
     * 栏目id
     */
    private Integer typeid;

    /**
     * 栏目名称
     */
    private String typename;

    /**
     * 栏目地址，栏目表的数据
     */
    private String typedir;

    /**
     * 经纪人
     */
    private String houseAgent;

    /**
     * 城市
     */
    private String city;

    /**
     * 更新时间
     */
    private Integer senddate;

    /**
     * 分享小标题
     * 2021.2.2新增字段
     */
    private String ShareTitle;

    /**
     * 上下架
     */
    private Integer Upper;
}
