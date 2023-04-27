package com.centanet.news.entity.vo;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 13:40
 */
@Data
@Accessors(chain=true)
public class ArchivesVO {
    /**
     * 平台
     */
    private String platform;
    /**
     * 城市
     */
    private String cityen;
    /**
     * 栏目id （typeid还是typeid2（2这个参数没用））
     */
    private Integer typeid;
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
    private Integer pagesize;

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
    private Integer isdesc;

    /**
     * location 参数
     * null right baike
     */
    private String location;

    /**
     * 经济人参数
     * 两个功能：1. 如果不为空，查询C管家的数据。且文章表的writer参数就是这个houseagent
     * 2. 如果为空，查询非C管家的数据，writer表的参数是writer，且是模糊查询
     *
     */
    private String houseagent;


    /**
     * 房源id
     * 用于根据房源查询文章
     */
    private String oid;

    /**
     * 房源类型
     * 用于根据房源查询文章
     */
    private String otype;

    /**
     * 发布时间
     * 用于根据发布时间查询文章
     */
    private Integer pubdate;

    /**
     * 轮播图
     * 深圳需求：读取自【楼市头条】、【新房入市】两个栏目最近更新的4条内容进行轮播，按照最近4条更新的时间倒序排列，优先显示最新更新的资讯；
     * 单独给深圳加个参数，用于调节轮播获取的栏目数据
     */
    private String banner;

    /**
     * 测试参数
     */
    private String testparam;
}
