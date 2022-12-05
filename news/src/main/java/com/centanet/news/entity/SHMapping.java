package com.centanet.news.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 上海资讯
 * @author 刘鑫齐
 * @since 2022-02-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="SHMapping对象", description="上海资讯跳转URL存放")
@TableName("sh_mapping")
public class SHMapping {

    @ApiModelProperty(value = "对应Archives id")
    @TableField("archivesid")
    private Integer archivesid;

    @ApiModelProperty(value = "跳转对应的上海资讯URL")
    @TableField("url")
    private String url;

}
