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
@ApiModel(value="DedeViewHistory对象", description="访问详情表")
@TableName("dede_viewhistory")
public class DedeViewHistory implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "主键id")
    @TableId(value = "HistoryID", type = IdType.AUTO)
    private Integer historyId;

    @ApiModelProperty(value = "文章id")
    @TableField("HistoryValue")
    private Integer historyValue;

    @ApiModelProperty(value = "城市简称")
    @TableField("CityEn")
    private String cityEn;

    @ApiModelProperty(value = "访问来源：Wap、pc、wechat_Card、App_IO")
    @TableField("AppName")
    private String appName;

    // 幸好代码是自动生成的。不然这个拼写错误肯定会坑我半天
    @ApiModelProperty(value = "详情页完整URL")
    @TableField("HistorytUrl")
    private String historytUrl;

    @ApiModelProperty(value = "不知道什么字段，暂时用不上")
    @TableField("Referer")
    private String referer;

    @ApiModelProperty(value = "时间搓")
    @TableField("CreateTime")
    private Integer createTime;


}
