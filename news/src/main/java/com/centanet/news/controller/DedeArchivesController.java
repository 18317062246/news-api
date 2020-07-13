package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.SendRequestVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeArchivesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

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
@CrossOrigin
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
    public Result getNewsList(HttpServletRequest request,ArchivesVO archivesVO) {


        return dedeArchivesService.listArchivesByCondition(request,archivesVO);
    }

    /**
     * 接口三 详情接口
     * https://news.centanet.com/api/getnewscontent
     * @param city cityen 参数，要么在请求头，要么在列表里
     * @param platform 平台参数
     * @param id 咨询id
     * @return 返回咨询详情列表
     */
    @GetMapping("getnewscontent")
    @ResponseBody
    public ListResult getNewsContent(HttpServletRequest request, @RequestParam(value = "cityen",required = false)String city, @RequestParam(value = "platform",required = false) String platform, @RequestParam(value = "newsid", required = false) Integer id) {
        // 不区分大小写。获取参数
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);

        // 验证平台和城市参数是否上传.以及验证平台是否支持
        String result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return ListResult.error().msg(result);
        }
        if (allParameterMap.get("newsid") == null) {
            return ListResult.error().msg("必须上传newsid参数");
        }
        return dedeArchivesService.getNewsContentById(Integer.valueOf(allParameterMap.get("newsid")));
    }

    /**
     * 接口六
     * 保存文章
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     * @return 返回结果
     */
    @GetMapping("wechatupdate")
    @ResponseBody
    public Result weChatUpdate(HttpServletRequest request, WechatUpdateVO wechatUpdateVO) {

        return dedeArchivesService.weChatUpdate(request,wechatUpdateVO);
    }

    /**
     * 接口七
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     */
    @GetMapping("wechatdelete")
    @ResponseBody
    public Result weChatDelete(HttpServletRequest request,@RequestParam(value = "newsid",required = false) Integer id) {
        return dedeArchivesService.weChatDelete(request);
    }

    /**
     * 接口四 https://news.centanet.com/api/SendRequest
     * C管家链接解析接口
     */
    @GetMapping("SendRequest")
    @ResponseBody
    public Result sendRequest(HttpServletRequest request, SendRequestVO sendRequestVO) {
        Map<String,String> paramMap = RequestHelper.getAllParameterMap(request);
        String result = RequestHelper.verifyCityOrPlatform(paramMap.get("cityen"),paramMap.get("platform"));
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }

        try {
            // Vo转化
            FillVoHelper.fillVo(paramMap,sendRequestVO);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        return dedeArchivesService.sendRequest(sendRequestVO);
    }
}

