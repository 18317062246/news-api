package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.helpper.PlatformSupportHelper;
import com.centanet.news.service.IDedeArchivesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@RestController
@RequestMapping("/api")
public class DedeArchivesController {
    private IDedeArchivesService dedeArchivesService;
    @Autowired
    public DedeArchivesController(IDedeArchivesService dedeArchivesService) {
        this.dedeArchivesService = dedeArchivesService;
    }
    /**
     * 这个是为了测试项目搭建是否合理设置的。主要不要用list返回。因为数据太多了
     */
    @GetMapping("list")
    @ResponseBody
    public Result listArchives(){
        return Result.ok().data("item",dedeArchivesService.getById(280));
    }

    @GetMapping("getnewslist")
    @ResponseBody
    public Result getNewsList(ArchivesVO archivesVO) {
        // 老规矩 平台和参数这两个参数必须有
        if (archivesVO.getPlatform() == null || archivesVO.getCityEn() == null) {
            return Result.error().msg("参数错误");
        }
        // 如果平台不支持
        if (!PlatformSupportHelper.isPlatformSupport(archivesVO.getPlatform())) {
            return Result.error().msg("平台不支持");
        }

        return dedeArchivesService.listArchivesByCondition(archivesVO);
    }

    @GetMapping("getnewscontent")
    @ResponseBody
    public Result getNewsContent(@RequestParam("cityen")String city,@RequestParam("paltform") String platform, @RequestParam("newsid") Integer id) {
        // 如果平台不支持
        if (!PlatformSupportHelper.isPlatformSupport(platform)) {
            return Result.error().msg("平台不支持");
        }
        return dedeArchivesService.getNewsContentById(id);
    }

    /**
     * 保存文章
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     * @return
     */
    @GetMapping("wechatupdate")
    @ResponseBody
    public Result weChatUpdate(HttpServletRequest request, WechatUpdateVO wechatUpdateVO) {

        return dedeArchivesService.weChatUpdate(request,wechatUpdateVO);
    }

    /**
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     */
    @GetMapping("wechatdelete")
    @ResponseBody
    public Result weChatDelete(HttpServletRequest request) {
        return dedeArchivesService.weChatDelete(request);
    }
}

