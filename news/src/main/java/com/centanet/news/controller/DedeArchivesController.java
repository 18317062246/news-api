package com.centanet.news.controller;

import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.*;
import com.centanet.news.handler.NewsException;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.LoggerHelper;
import com.centanet.news.helpper.NewsVerifyHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeArchivesService;
import com.google.gson.Gson;
import io.swagger.annotations.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.converter.json.GsonHttpMessageConverter;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;
import java.util.Objects;

import static com.centanet.news.constant.SpecialTopicEnum.CGJZT;

/**
 * <p>
 * 前端控制器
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
     * <p>
     * 新增的专题查询也用这个接口 请求参数为 writter（工号), otype="cgjzt"
     *
     * @return 返回文章列表
     */
    @GetMapping("getnewslist")
    @ResponseBody
    @ApiOperation(value = "获取文章列表", notes = "获取文章列表， 默认page=1，pagesize=15，order=0,isdesc=1，根据文章发布时间排序最近时间靠前。")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen", value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description", value = "简介", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent", value = "经纪人工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "isdesc", value = "0:正序、1：倒序  ，不传默认1", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "location", value = "位置", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "oid", value = "房源ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "order", value = "0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "otype", value = "房源类型 当查询的是专题时此字段仅代表与资讯区分开值为常量cgjzt", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "page", value = "当前第几页", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "pagesize", value = "页面大小", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "platform", value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "pubdate", value = "发布时间", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "source", value = "来源", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title", value = "标题", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "typeid", value = "栏目id", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "upper", value = "上下架", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "writer", value = "作者", paramType = "query", dataType = "String")
    })
    public Result getNewsList(HttpServletRequest request, ArchivesVO archivesVO) {
        LoggerHelper.logInfo(request);
        String isError = NewsVerifyHelper.myPretreatment(request, archivesVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        return dedeArchivesService.listArchivesByCondition(archivesVO);
    }

    /******************************测试查询文章列表 BEGIN ********************************/
    @GetMapping("getnewslisttest")
    @ResponseBody
    @ApiOperation(value = "获取文章列表(Test)", notes = "获取文章列表， 默认page=1，pagesize=15，order=0,isdesc=1，根据文章发布时间排序最近时间靠前。")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen", value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description", value = "简介", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent", value = "经纪人工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "isdesc", value = "0:正序、1：倒序  ，不传默认1", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "location", value = "位置", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "oid", value = "房源ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "order", value = "0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "otype", value = "房源类型", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "page", value = "当前第几页", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "pagesize", value = "页面大小", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "platform", value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "pubdate", value = "发布时间", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "source", value = "来源", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title", value = "标题", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "typeid", value = "栏目id", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "upper", value = "上下架", paramType = "query", dataType = "java.lang.Integer"),
            @ApiImplicitParam(name = "writer", value = "作者", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "testparam", value = "测试参数", paramType = "query", dataType = "String")
    })
    public Result getNewsListTest(HttpServletRequest request, ArchivesVO archivesVO) {
        LoggerHelper.logInfo(request);
        String isError = NewsVerifyHelper.myPretreatment(request, archivesVO);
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
     *
     * @return 返回咨询详情列表
     */
    @GetMapping("getnewscontent")
    @ResponseBody
    @ApiOperation(value = "获取文章详情", notes = "获取文章详情")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen", value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform", value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid", value = "文章id 查询专题时表示专题id", paramType = "query", dataType = "Integer"),
            @ApiImplicitParam(name = "writer", value = "工号 用于专题查询", paramType = "query", dataType = "Integer"),
            @ApiImplicitParam(name = "type", value = "cgjzt 用于表示查询专题无其他用处", paramType = "query", dataType = "Integer")
    })
    public ListResult getNewsContent(HttpServletRequest request) {
        LoggerHelper.logInfo(request);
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
        String type = allParameterMap.get("type");
        // 如果type=cgjzt 表示查询的是专题
        if (type!=null&&CGJZT.getValue().equals(type)) {
            String writer = allParameterMap.get("writer");
            String cityen = allParameterMap.get("cityen");
            if (type == null || writer == null ) {
                return ListResult.error().msg("必须上传type writer 等参数");
            }
            ListResult listResult = dedeArchivesService.getSpecialTopicById(writer, id, cityen);
            return listResult;
        }

        return dedeArchivesService.getNewsContentById(Integer.valueOf(id));
    }
/**=================================查询文章详情 END=================================**/


/**=================================保存文章 START=================================**/
    /**
     * 接口六
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     *
     * @return 返回结果
     */
    @GetMapping("wechatupdate")
    @ResponseBody
    @ApiOperation(value = "C管家-保存文章", notes = "文章上架，调用此步骤之后文章显示上架状态")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen", value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "description", value = "文章摘要", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseagent", value = "经纪人员工编号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid", value = "文章ID", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform", value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "title", value = "文章标题", paramType = "query", dataType = "String")
    })
    public Result weChatUpdate(HttpServletRequest request, WechatUpdateVO wechatUpdateVO) {
        LoggerHelper.logInfo(request);
        Map<String, String> paramMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        String result = RequestHelper.basicVerify(paramMap);
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        // 资讯id
        if (paramMap.get(NEWSID) == null) {
            return Result.error().msg("资讯id为空无法进行操作");
        }
        try {
            FillVoHelper.fillVo(paramMap, wechatUpdateVO);
        } catch (IllegalAccessException e) {
            throw new NewsException(412, "参数转化出错,出错的位置：getNewsList方法转化archivesVo时出错", e);
        }
        return dedeArchivesService.weChatUpdate(wechatUpdateVO);
    }
/**=================================保存文章 END=================================**/

    /**
     * 接口七
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     */
    @GetMapping("wechatdelete")
    @ResponseBody
    @ApiOperation(value = "C管家-删除文章", notes = "文章下架")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen", value = "城市", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform", value = "平台", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "writer", value = "工号 --用于删除专题", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid", value = "文章id --删除专题时表示专题id", paramType = "query", dataType = "java.lang.Integer")
    })
    public Result weChatDelete(HttpServletRequest request) {
        LoggerHelper.logInfo(request);

        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        String result = RequestHelper.basicVerify(allParameterMap);
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        String id = allParameterMap.get(NEWSID);
        String writer = allParameterMap.get("writer");
        // 有工号表示删除的是专题
        if (StringUtils.isNotEmpty(writer)) {
            String cityen = allParameterMap.get("cityen");
            Result resultA = dedeArchivesService.deleteTopic(writer, id, cityen);
            return resultA;
        }
        if (id != null && !"".equals(id.trim())) {
            return dedeArchivesService.weChatDelete(Integer.valueOf(id.trim()));
        }
        return Result.error().msg("newsid 参数输入不正确");

    }

/**=================================下架删除文章 START=================================**/
/**=================================下架文章删除 END=================================**/


/**=================================C管家链接解析 START=================================**/
    /**
     * 接口四 https://news.centanet.com/api/SendRequest
     * C管家链接解析接口
     */
    @GetMapping("SendRequest")
    @ResponseBody
    @ApiOperation(value = "C管家-链接解析", notes = "C管家-链接解析")
    public Result sendRequest(HttpServletRequest request, SendRequestVO sendRequestVO) {
        LoggerHelper.logInfo(request);
        String isError = NewsVerifyHelper.myPretreatment(request, sendRequestVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        // URL是必填的参数。先校验
        if (sendRequestVO.getUrl() == null) {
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
    @ApiOperation(value = "根据关联房源查询对应的文章", notes = "根据关联房源查询对应的文章")
    public Result getnewsrelater(HttpServletRequest request, NewsRelatedVO newsRelatedVO) {
        LoggerHelper.logInfo(request);
        String isError = NewsVerifyHelper.myPretreatment(request, newsRelatedVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        return dedeArchivesService.getnewsrelaterID(newsRelatedVO);
    }

    /**
     * =================================根据关联房源查询对应的文章 END=================================
     **/
    /**
     * 创建或更新专题
     *
     * @param request
     * @param vo
     * @return
     */
    @PostMapping("createOrUpdateSpecialTopic")
    @ResponseBody
    @ApiOperation(value = "创建专题", notes = "注意字段的值要合法")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "writer", value = "工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "id", value = "专题id 可选", paramType = "query", dataType = "int", example = "0"),
            @ApiImplicitParam(name = "specialTopicName", value = "专题名", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "specialTopicType", value = "专题类型", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "topicTemplate.color", value = "专题背景色", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "topicTemplate.iconUrl", value = "专题图片地址", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseList[0].houseId", value = "房源id", paramType = "query", dataType = "String"),

    })
    @ApiResponses(value = {
            @ApiResponse(code = 200,
                    message = "成功",
                    response = Result.class,
                    examples = @Example(value = @ExampleProperty(value = "100",
                            mediaType = "Result.topicId")))
    })
    public Result createSpecialTopic(HttpServletRequest request, @RequestBody SpecialTopicVo vo) {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        LoggerHelper.logInfo(request);
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        String isError = RequestHelper.basicVerify(allParameterMap);
        String cityen = allParameterMap.get("cityen");
        if (Objects.nonNull(cityen)) {
            vo.setCityen(cityen);
        }
        if (StringUtils.isNotEmpty(isError)) {
            return Result.error().msg(isError);
        }
        String writer = vo.getWriter();
        if (StringUtils.isEmpty(writer)) {
            stopWatch.stop();
            return Result.error().msg("工号!! 不可为空").elapsed(stopWatch.getTotalTimeMillis());
        }
        if (StringUtils.isEmpty(vo.getSpecialTopicName())) {
            stopWatch.stop();
            return Result.error().msg("专题名!! 不可为空").elapsed(stopWatch.getTotalTimeMillis());
        }
        if (StringUtils.isEmpty(vo.getSpecialTopicType())) {
            stopWatch.stop();
            return Result.error().msg("专题类型!! 不可为空").elapsed(stopWatch.getTotalTimeMillis());
        }
        TopicTemplate topicTemplate = vo.getTopicTemplate();
        if (Objects.nonNull(topicTemplate) && (StringUtils.isEmpty(topicTemplate.getColor())
                || StringUtils.isEmpty(topicTemplate.getIconurl()))) {
            stopWatch.stop();
            return Result.error().msg("模板背景色或图片地址!! 不可为空").elapsed(stopWatch.getTotalTimeMillis());
        }
        Result result = dedeArchivesService.createOrUpdateSpecialTopic(vo);
        stopWatch.stop();
        return result.elapsed(stopWatch.getTotalTimeMillis());

    }

    /**
     * 应领导要求 重新修改一版  因为前端没时间测试  先搁置
     * @param request
     * @param map
     * @return
     */
//    @PostMapping("createOrUpdateSpecialTopic")
    @ResponseBody
    @ApiOperation(value = "创建专题", notes = "注意字段的值要合法")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "writer", value = "工号", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "id", value = "专题id 可选", paramType = "query", dataType = "int", example = "0"),
            @ApiImplicitParam(name = "specialTopicName", value = "专题名", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "specialTopicType", value = "专题类型", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "topicTemplate.color", value = "专题背景色", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "topicTemplate.iconUrl", value = "专题图片地址", paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "houseList[0].houseId", value = "房源id", paramType = "query", dataType = "String"),

    })
    @ApiResponses(value = {
            @ApiResponse(code = 200,
                    message = "成功",
                    response = Result.class,
                    examples = @Example(value = @ExampleProperty(value = "100",
                            mediaType = "Result.topicId")))
    })
    public Result createSpecialTopic2(HttpServletRequest request, @RequestBody Map<String,Object> map) {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        LoggerHelper.logInfo(request);
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        String isError = RequestHelper.basicVerify(allParameterMap);
        String cityen = allParameterMap.get("cityen");
        if (Objects.nonNull(cityen)) {
            map.put("cityen",cityen);
        }
        if (StringUtils.isNotEmpty(isError)) {
            return Result.error().msg(isError);
        }
        String writer = (String)map.get("writer");
        if (StringUtils.isEmpty(writer)) {
            stopWatch.stop();
            return Result.error().msg("工号!! 不可为空").elapsed(stopWatch.getTotalTimeMillis());
        }

        Result result = dedeArchivesService.createOrUpdateSpecialTopic(map);
        stopWatch.stop();
        return result.elapsed(stopWatch.getTotalTimeMillis());

    }
}

