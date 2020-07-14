package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.entity.vo.ViewHistoryVO;
import com.centanet.news.helpper.NewsVerifyHelper;
import com.centanet.news.service.IDedeViewHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping("/api")
@CrossOrigin
public class DedeViewHistoryController {

    @Autowired
    IDedeViewHistoryService dedeViewHistoryService;

    /**
     * 对应接口 https://news.centanet.com/api/NewsAddToVisit
     * 增加文章点击量
     * @return 返回list的统一返回格式
     */
    @GetMapping("NewsAddToVisit")
    @ResponseBody
    public Result addNewsVisit(HttpServletRequest request, ViewHistoryVO viewHistoryVO) {

        String isError = NewsVerifyHelper.myPretreatment(request,viewHistoryVO);
        if (isError != null) {
            return Result.error().msg(isError);
        }
        return dedeViewHistoryService.addNewsVisit(viewHistoryVO);

    }

}

