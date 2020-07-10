package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeArcTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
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
@CrossOrigin
public class DedeArcTypeController {

    @Autowired
    private IDedeArcTypeService dedeArcTypeService;

    /**
     * 资讯类型接口
     * @return
     *
     * 2020年7月7日13:28:55 已经完工。但是我的返回格式可能有问题。我看目前的是多级格式，一程接一程嵌套。但是我目前的就只有两级格式
     */
    @GetMapping("/api/getcolumnlist")
    public ListResult getColumnList(HttpServletRequest request, ArcTypeVO arcTypeVO) {
        // 老规矩 平台和参数这两个参数必须有
        // 不区分大小写。获取参数
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传.以及验证平台是否支持
        Result result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (result != null) {
           // return result; 不能反悔result，需要转一下
            return ListResult.error().msg(result.getMsg());
        }
        FillVoHelper.FillArcTypeVO(allParameterMap,arcTypeVO);
        return dedeArcTypeService.listArcType(arcTypeVO);

    }

}

