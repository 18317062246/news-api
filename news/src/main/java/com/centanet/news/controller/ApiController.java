package com.centanet.news.controller;

import com.centanet.common.Result;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.PlatformSupportHelper;
import com.centanet.news.service.IDedeArcTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 15:17
 */
@RestController
public class ApiController {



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
