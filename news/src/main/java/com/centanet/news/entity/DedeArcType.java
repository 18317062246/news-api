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
@ApiModel(value="DedeArcType对象", description="文章栏目表")
@TableName("dede_arctype")
public class DedeArcType implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "文章栏目ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "父栏目id")
    @TableField("topid")
    private Integer topId;

    @ApiModelProperty(value = "排序")
    @TableField("sortrank")
    private Integer sortRank;

    @ApiModelProperty(value = "栏目名称")
    private String typename;

    @ApiModelProperty(value = "栏目地址")
    @TableField("typedir")
    private String typeDir;

    @ApiModelProperty(value = "城市")
    private String city;

    @ApiModelProperty(value = "经纪人")
    @TableField("houseAgent")
    private String houseAgent;

    @ApiModelProperty(value = "栏目位置，默认为空，取出左边和右侧栏 右侧设为right，百科设为baike")
    private String location;

    @ApiModelProperty(value = "icon地址")
    private String iconurl;

    @ApiModelProperty(value = "图标色值")
    private String color;


}
