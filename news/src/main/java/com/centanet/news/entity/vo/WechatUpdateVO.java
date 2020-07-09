package com.centanet.news.entity.vo;

import lombok.Data;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/9 8:48
 * 相关接口：https://news.centanet.com/api/WechatUpdate 将文章显示为上架状态
 */
@Data
public class WechatUpdateVO {

    /**
     * 因为我要接收的前端参数不区分大小写，而且我后面都是通过小写转化接收的
     * 所以我这里全部用小写
     */
    private String platform;
    private String cityen;
    private Integer newsid;
    private String houseagent;
    private String title;
    private String description;

}
