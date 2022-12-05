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
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘鑫齐
 * @since 2020-07-06
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class DedeArchivesController {

    public static final String NEWSID = "newsid";

    @Autowired
    private IDedeArchivesService dedeArchivesService;

/**=================================查询文章列表 START=================================**/
    /**
     * 接口二 文章列表
     * https://news.centanet.com/api/getnewslist
     * @return 返回文章列表
     */
    @GetMapping("getnewslist")
    @ResponseBody
    @ApiOperation(value = "获取文章列表",notes = "获取文章列表， 默认page=1，pagesize=15，order=0,isdesc=1，根据文章发布时间排序最近时间靠前。")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description",value = "简介", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent",value = "经纪人工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "isdesc",value = "0:正序、1：倒序  ，不传默认1", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "location",value = "位置", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "oid",value = "房源ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "order",value = "0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "otype",value = "房源类型", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "page",value = "当前第几页", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "pagesize",value = "页面大小", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "platform",value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "pubdate",value = "发布时间", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "source",value = "来源", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title",value = "标题", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "typeid",value = "栏目id", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "upper",value = "上下架", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "writer",value = "作者", paramType = "query", dataType = "String")
    })
    public Result getNewsList(HttpServletRequest request,ArchivesVO archivesVO) {
        String isError = NewsVerifyHelper.myPretreatment(request,archivesVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        return dedeArchivesService.listArchivesByCondition(archivesVO);
    }
    /******************************测试查询文章列表 BEGIN ********************************/
    @GetMapping("getnewslisttest")
    @ResponseBody
    @ApiOperation(value = "获取文章列表(Test)",notes = "获取文章列表， 默认page=1，pagesize=15，order=0,isdesc=1，根据文章发布时间排序最近时间靠前。")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description",value = "简介", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent",value = "经纪人工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "isdesc",value = "0:正序、1：倒序  ，不传默认1", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "location",value = "位置", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "oid",value = "房源ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "order",value = "0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "otype",value = "房源类型", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "page",value = "当前第几页", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "pagesize",value = "页面大小", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "platform",value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "pubdate",value = "发布时间", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "source",value = "来源", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title",value = "标题", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "typeid",value = "栏目id", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "upper",value = "上下架", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "writer",value = "作者", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "testparam",value = "测试参数", paramType = "query", dataType = "String")
    })
    public Result getNewsListTest(HttpServletRequest request,ArchivesVO archivesVO) {
        String isError = NewsVerifyHelper.myPretreatment(request,archivesVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        return dedeArchivesService.listArchivesByCondition(archivesVO);
    }
    /******************************测试查询文章列表 BEGIN ********************************/
/**=================================查询文章列表 END=================================**/



/**=================================查询文章详情 START=================================**/
    /**
     * 接口三 详情接口
     * https://news.centanet.com/api/getnewscontent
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
/**=================================查询文章详情 END=================================**/



/**=================================保存文章 START=================================**/
    /**
     * 接口六
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     * @return 返回结果
     */
    @GetMapping("wechatupdate")
    @ResponseBody
    @ApiOperation(value = "C管家-保存文章",notes = "文章上架，调用此步骤之后文章显示上架状态")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description",value = "文章摘要", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent",value = "经纪人员工编号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid",value = "文章ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform",value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title",value = "文章标题", paramType = "query", dataType = "String")
    })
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
/**=================================保存文章 END=================================**/



/**=================================下架删除文章 START=================================**/
    /**
     * 接口七
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     */
    @GetMapping("wechatdelete")
    @ResponseBody
    @ApiOperation(value = "C管家-删除文章",notes = "文章下架")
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
/**=================================下架文章删除 END=================================**/



/**=================================C管家链接解析 START=================================**/
    /**
     * 接口四 https://news.centanet.com/api/SendRequest
     * C管家链接解析接口
     */
    @GetMapping("SendRequest")
    @ResponseBody
    @ApiOperation(value = "C管家-链接解析",notes = "C管家-链接解析")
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
/**=================================C管家链接解析 END=================================**/



/**=================================根据关联房源查询对应的文章 START=================================**/
    /**
     * 根据关联房源查询对应的文章
     * 接口五 https://news.centanet.com/api/getnewsrelater
     */
    @GetMapping("getnewsrelater")
    @ResponseBody
    @ApiOperation(value = "根据关联房源查询对应的文章",notes = "根据关联房源查询对应的文章")
    public Result getnewsrelater(HttpServletRequest request, NewsRelatedVO newsRelatedVO){
        String isError=NewsVerifyHelper.myPretreatment(request,newsRelatedVO);
        if(isError != null){
            return Result.error().msg(isError);
        }
        return dedeArchivesService.getnewsrelaterID(newsRelatedVO);
    }
/**=================================根据关联房源查询对应的文章 END=================================**/
}

