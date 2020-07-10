package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.entity.vo.ViewHistoryVO;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.service.IDedeViewHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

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
public class DedeViewHistoryController {

    @Autowired
    IDedeViewHistoryService dedeViewHistoryService;

    /**
     * 对应接口 https://news.centanet.com/api/NewsAddToVisit
     * 增加文章点击量
     * @return
     */
    @GetMapping("NewsAddToVisit")
    @ResponseBody
    public Result addNewsVisit(HttpServletRequest request, ViewHistoryVO viewHistoryVO) {

        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传
        Result result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (result != null) {
            return result;
        }
        FillVoHelper.FillViewHistoryVO(allParameterMap,viewHistoryVO);

        return dedeViewHistoryService.addNewsVisit(viewHistoryVO);

    }

}

