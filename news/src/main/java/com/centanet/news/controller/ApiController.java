package com.centanet.news.controller;

import com.centanet.common.Result;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.PlatformSupportHelper;
import com.centanet.news.service.IDedeArcTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 15:17
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private IDedeArcTypeService dedeArcTypeService;

    /**
     * 资讯类型接口
     * @return
     */
    @GetMapping("getcolumnlist")
    public Result getColumnList(ArcTypeVO arcTypeVO) {
        if (arcTypeVO.getPlatform() == null || arcTypeVO.getPlatform() == null) {
            return Result.error().msg("参数错误");
        }
        // 如果平台不支持
        if (!PlatformSupportHelper.isPlatformSupport(arcTypeVO.getPlatform())) {
            return Result.error().msg("平台不支持");
        }
        System.out.println("API controller没有出错");
        return Result.ok().data("Result:",dedeArcTypeService.listArcType(arcTypeVO));
    }

    /**
     * 获取文章列表接口
     * https://news.centanet.com /api /getnewslist
     */

    /**
     * 详情接口
     * https://news.centanet.com/api/getnewscontent
     */

    /**
     * 增加文章点击量
     * https://news.centanet.com/api/NewsAddToVisit
     */

    /**
     * C管家文章链接解析接口 --这个最难，要写爬虫爬取数据，最后再做
     * https://news.centanet.com/api/SendRequest
     */

    /**
     * 保存文章
     * https://news.centanet.com/api/WechatUpdate
     */

    /**
     * 删除文章
     * https://news.centanet.com/api/WechatDelete
     */
}
