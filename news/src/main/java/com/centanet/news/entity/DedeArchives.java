package com.centanet.news.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="DedeArchives对象", description="文章相关信息")
@TableName("dede_archives")
@Accessors(chain=true)
public class DedeArchives implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "文章id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "父文章id")
    @TableField("typeid")
    private Integer typeId;

    @ApiModelProperty(value = "现在不用的字段")
    @TableField("typeid2")
    private String typeId2;

    @ApiModelProperty(value = "排序字段")
    @TableField("sortrank")
    private Integer sortRank;

    @ApiModelProperty(value = "类型 url表示跳转文章 content表示仅有内容")
    private String flag;

    @ApiModelProperty(value = "点击量")
    private Integer click;

    @ApiModelProperty(value = "文章标题")
    private String title;

    @ApiModelProperty(value = "文章作者")
    private String writer;

    @ApiModelProperty(value = "文章来源")
    private String source;

    @ApiModelProperty(value = "缩列图")
    @TableField("litpic")
    private String litPic;

    @ApiModelProperty(value = "发布时间戳")
    @TableField("pubdate")
    private Integer pubDate;

    @ApiModelProperty(value = "更新时间戳")
    @TableField("senddate")
    private Integer sendDate;

    @ApiModelProperty(value = "关键字")
    private String keywords;

    @ApiModelProperty(value = "简介")
    private String description;

    @ApiModelProperty(value = "标签")
    private String label;

    @ApiModelProperty(value = "上下架1表示上架。0表示下架（相当于逻辑删除）")
    @TableField("Upper")
    private Integer upper;

    @ApiModelProperty(value = "分享小标题")
    @TableField("ShareTitle")
    private String ShareTitle;

    @ApiModelProperty(value = "下架理由")
    @TableField("OffReason")
    private String OffReason;

}
