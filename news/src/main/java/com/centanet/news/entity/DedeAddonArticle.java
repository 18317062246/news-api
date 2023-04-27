package com.centanet.news.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
@ApiModel(value="DedeAddonArticle对象", description="文章内容")
@TableName("dede_addonarticle")
@Accessors(chain = true)
public class DedeAddonArticle implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "文章编号id")
    @TableId(value = "aid", type = IdType.INPUT)
    private Integer aid;

    @ApiModelProperty(value = "文章栏目id")
    @TableField("typeid")
    private Integer typeId;

    @ApiModelProperty(value = "文章内容")
    @TableField("body")
    private String body;

    @ApiModelProperty(value = "跳转URL")
    @TableField("redirecturl")
    private String redirectUrl;


}
