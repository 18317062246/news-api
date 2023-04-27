package com.centanet.news.controller;


import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.LoggerHelper;
import com.centanet.news.helpper.NewsVerifyHelper;
import com.centanet.news.service.IDedeArcTypeService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
@CrossOrigin
public class DedeArctypeController {

    @Autowired
    private IDedeArcTypeService dedeArcTypeService;

    /**
     * 资讯类型接口
     * @return 返回类型统一返回格式
     *
     * 2020年7月7日13:28:55 已经完工。但是我的返回格式可能有问题。我看目前的是多级格式，一程接一程嵌套。但是我目前的就只有两级格式
     */
    @GetMapping("/api/getcolumnlist")
    @ApiOperation(value = "获取栏目列表",notes = "获取栏目列表")
    public ListResult getColumnList(HttpServletRequest request, ArcTypeVO arcTypeVO) {
        LoggerHelper.logInfo(request);
        String isError = NewsVerifyHelper.myPretreatment(request,arcTypeVO);
        if (isError != null) {
            return ListResult.error().msg(isError);
        }
        return dedeArcTypeService.listArcType(arcTypeVO);
    }

}

