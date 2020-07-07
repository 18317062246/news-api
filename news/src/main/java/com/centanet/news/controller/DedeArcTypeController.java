package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.helpper.PlatformSupportHelper;
import com.centanet.news.service.IDedeArcTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@RestController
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
    public Result getColumnList(ArcTypeVO arcTypeVO) {
        if (arcTypeVO.getPlatform() == null || arcTypeVO.getPlatform() == null) {
            return Result.error().msg("参数错误");
        }
        // 如果平台不支持
        if (!PlatformSupportHelper.isPlatformSupport(arcTypeVO.getPlatform())) {
            return Result.error().msg("平台不支持");
        }
        List<ArcTypeDTO> list = dedeArcTypeService.listArcType(arcTypeVO);
        int total = list.size();
        return Result.ok().data("Result", list).machineName().total(total);
    }

}

