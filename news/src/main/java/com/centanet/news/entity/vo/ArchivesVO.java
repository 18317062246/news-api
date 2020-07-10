package com.centanet.news.entity.vo;

import lombok.Builder;
import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 13:40
 */
@Data
public class ArchivesVO {
    /**
     * 平台
     */
    private String platform;
    /**
     * 城市
     */
    private String cityEn;
    /**
     * 栏目id （typeid还是typeid2（2这个参数没用））
     */
    private Integer typeId;
    /** 标题  （模糊查询）
     *
     */
    private String title;

    /** 来源 （模糊查询）
     *
     */
    private String source;

    /** 作者 （模糊查询）
     *
     */
    private String writer;

    /** 简介 （模糊查询）
     *
     */
    private String description;

    /** 当前第几页 （分页功能参数之一） 默认值为1
     *
     */

    private Integer page;

    /** 页面大小 **（分页功能参数之一）** 默认值15
     *
     */
    private Integer pageSize;

    /**
    *  上下架状态参数。（默认值等于1）（1是上架） 默认值1
     */
    private Integer upper;

    /** 0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0    **（排序方式，估计还得写个动态查询）**
     *
     */
    private Integer order;

    /** 0:正序、1：倒序 ，不传默认1 （排序功能之一）
     *
     */
    private Integer isDesc;

    /**
     * location 参数
     * null right baike
     */
    public String location;
}
