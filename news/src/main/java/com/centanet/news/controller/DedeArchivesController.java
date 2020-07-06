package com.centanet.news.controller;


import com.centanet.common.Result;
import com.centanet.news.service.IDedeArchivesService;
import net.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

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
public class DedeArchivesController {
    private IDedeArchivesService dedeArchivesService;
    @Autowired
    public DedeArchivesController(IDedeArchivesService dedeArchivesService) {
        this.dedeArchivesService = dedeArchivesService;
    }
    /**
     * 这个是为了测试项目搭建是否合理设置的。主要不要用list返回。因为数据太多了
     */
    @GetMapping("list")
    @ResponseBody
    public Result listArchives(){
        return Result.ok().data("item",dedeArchivesService.getById(280));
    }

}

