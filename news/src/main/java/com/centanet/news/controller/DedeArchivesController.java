package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.SendRequestVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.handler.NewsException;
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

        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        String result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        String newsid = allParameterMap.get("newsid");
        if (newsid != null && !"".equals(newsid)){
            id = Integer.valueOf(newsid);
            return dedeArchivesService.weChatDelete(id);
        }
        return Result.error().msg("newsid 参数输入不正确");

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
            throw  new NewsException(412,"参数转化出错,请检查是否有异常参数。出错的类为FillVoHelper");
        }
        return dedeArchivesService.sendRequest(sendRequestVO);
    }
}

