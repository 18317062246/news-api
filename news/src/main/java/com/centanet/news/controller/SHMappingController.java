package com.centanet.news.controller;

import io.swagger.annotations.Api;

/**
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.SHMappingVO;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.ISHMappingService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
**/
public class SHMappingController {
/**
 *  2022-08-29  liuxq  注释，该接口已无用  from 刘渝
    public static final String NEWSID = "newsid";

    @Autowired
    private ISHMappingService ishMappingService;

    @GetMapping("getnewsforshurl")
    @ResponseBody
    @ApiOperation(value = "上海获取文章URL专用",notes = "上海获取文章URL专用")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "cityen",value = "城市（必传）", required =true, paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "platform",value = "平台（必传）", required =true, paramType = "query", dataType = "String"),
            @ApiImplicitParam(name = "newsid",value = "文章ID（必传）", required =true, paramType = "query", dataType = "int"),
    })
    public ListResult getnewsforshurl(HttpServletRequest request, SHMappingVO shMappingVO) {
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
        return ishMappingService.listSHMappingByCondition(Integer.valueOf(id));
    }
**/
}
