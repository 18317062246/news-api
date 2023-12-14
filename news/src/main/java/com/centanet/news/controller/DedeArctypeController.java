package com.centanet.news.controller;


import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.LoggerHelper;
import com.centanet.news.helpper.NewsVerifyHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeArcTypeService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
        // 广州新增一个 楼市小知识 分类 在该分类下上传的文章不显示在中原找房外网，仅供经纪人转发分享至朋友圈或客户
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        String platform = allParameterMap.get("platform");
        String city = allParameterMap.get("cityen");
        ListResult result = dedeArcTypeService.listArcType(arcTypeVO);
        if(city.equals("gz")&&!platform.equals("wechat")){
            List<ArcTypeDTO> list = (List<ArcTypeDTO>)result.getResult();
            if (CollectionUtils.isNotEmpty(list)) {
                list = list.stream().filter(e-> !e.getColumnsName().equals("楼市小知识")).collect(Collectors.toList());
            }
            result.result(list);
        }
        return result;

//        return dedeArcTypeService.listArcType(arcTypeVO);
    }

}

