package com.centanet.news.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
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
@ApiModel(value="DedeViewhistory对象", description="")
public class DedeViewhistory implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "HistoryID", type = IdType.AUTO)
    private Integer HistoryID;

    @TableField("HistoryValue")
    private Integer HistoryValue;

    @TableField("CityEn")
    private String CityEn;

    @TableField("AppName")
    private String AppName;

    @TableField("HistorytUrl")
    private String HistorytUrl;

    @TableField("Referer")
    private String Referer;

    @TableField("CreateTime")
    private Integer CreateTime;


}
