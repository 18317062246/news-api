package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.NewsRelatedVO;
import com.centanet.news.entity.vo.SendRequestVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.handler.NewsException;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.NewsVerifyHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeArchivesService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

import static javax.xml.transform.OutputKeys.ENCODING;
import static org.springframework.http.RequestEntity.post;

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

    public static final String NEWSID = "newsid";

    @Autowired
    private IDedeArchivesService dedeArchivesService;


    /**
     * 接口二 文章列表
     * https://news.centanet.com/api/getnewslist
     *
     * @return 返回文章列表
     */
    @GetMapping("getnewslist")
    @ResponseBody
    public Result getNewsList(HttpServletRequest request,ArchivesVO archivesVO) {
        String isError = NewsVerifyHelper.myPretreatment(request,archivesVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }

        return dedeArchivesService.listArchivesByCondition(archivesVO);
    }

    /**
     * 接口三 详情接口
     * https://news.centanet.com/api/getnewscontent
     *
     * @return 返回咨询详情列表
     */
    @GetMapping("getnewscontent")
    @ResponseBody
    @ApiOperation(value = "获取文章详情",notes = "获取文章详情")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform",value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid",value = "文章id", paramType = "query", dataType = "Integer")
    })
    public ListResult getNewsContent(HttpServletRequest request) {
        // 不区分大小写。获取参数
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);

        // 验证平台和城市参数是否上传.以及验证平台是否支持
        String result = RequestHelper.basicVerify(allParameterMap);
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return ListResult.error().msg(result);
        }
        String id = allParameterMap.get(NEWSID);
        if (id == null) {
            return ListResult.error().msg("必须上传newsid参数");
        }
        return dedeArchivesService.getNewsContentById(Integer.valueOf(id));
    }

    /**
     * 接口六
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     * @return 返回结果
     */
    @GetMapping("wechatupdate")
    @ResponseBody
    public Result weChatUpdate(HttpServletRequest request, WechatUpdateVO wechatUpdateVO) {
        Map<String,String> paramMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        String result = RequestHelper.basicVerify(paramMap);
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        // 资讯id
        if (paramMap.get(NEWSID) ==null) {
            return Result.error().msg("资讯id为空无法进行操作");
        }
        try {
            FillVoHelper.fillVo(paramMap,wechatUpdateVO);
        } catch (IllegalAccessException e) {
            throw new NewsException(412, "参数转化出错,出错的位置：getNewsList方法转化archivesVo时出错", e);
        }
        return dedeArchivesService.weChatUpdate(wechatUpdateVO);
    }

    /**
     * 接口七
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     */
    @GetMapping("wechatdelete")
    @ResponseBody
    @ApiOperation(value = "删除文章接口",notes = "文章下架")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform",value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid",value = "文章id", paramType = "query", dataType = "java.lang.Integer")
    })
    public Result weChatDelete(HttpServletRequest request) {

        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        String result = RequestHelper.basicVerify(allParameterMap);
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        String id = allParameterMap.get(NEWSID);
        if (id != null && !"".equals(id.trim())){
            return dedeArchivesService.weChatDelete(Integer.valueOf(id.trim()));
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
        String isError = NewsVerifyHelper.myPretreatment(request,sendRequestVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        // URL是必填的参数。先校验
        if (sendRequestVO.getUrl() ==null){
            return Result.error().msg("请输入url参数");
        }
        return dedeArchivesService.sendRequest(sendRequestVO);
    }

    /**
    * 根据关联房源查询对应的文章
    */
    @GetMapping("getnewsrelater")
    @ResponseBody
    public Result getnewsrelater(HttpServletRequest request, NewsRelatedVO newsRelatedVO){
        String isError=NewsVerifyHelper.myPretreatment(request,newsRelatedVO);
        if(isError != null){
            return Result.error().msg(isError);
        }
        return dedeArchivesService.getnewsrelaterID(newsRelatedVO);
    }
}

