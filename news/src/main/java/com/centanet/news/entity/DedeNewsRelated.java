package com.centanet.news.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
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
@ApiModel(value="DedeNewsRelated对象", description="DedeNewsRelated对象")
@TableName("dede_newsrelated")
@Accessors(chain=true)
public class DedeNewsRelated implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "主键id")
    @TableId(value = "id", type = IdType.AUTO)
    @JsonProperty("Id")
    private Integer id;

    @JsonProperty("newsid")
    @ApiModelProperty(value = "文章id")
    @TableField("newsid")
    private Integer newsId;

    @JsonProperty("oid")
    @ApiModelProperty(value = "楼盘id")
    @TableField("oid")
    private String oId;

    @JsonProperty("otype")
    @ApiModelProperty(value = "楼盘类型")
    @TableField("otype")
    private String oType;

    @JsonProperty("pubdate")
    @ApiModelProperty(value = "发布时间戳")
    @TableField("pubdate")
    private Integer pubDate;


}
