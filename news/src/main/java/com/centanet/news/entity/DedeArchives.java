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
@ApiModel(value="DedeArchives对象", description="")
public class DedeArchives implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer typeid;

    private String typeid2;

    private Integer sortrank;

    private String flag;

    private Integer click;

    private String title;

    private String writer;

    private String source;

    private String litpic;

    private Integer pubdate;

    private Integer senddate;

    private String keywords;

    private String description;

    private String label;

    @TableField("Upper")
    private Integer Upper;


}
