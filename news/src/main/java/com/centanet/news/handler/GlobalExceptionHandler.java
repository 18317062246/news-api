package com.centanet.news.handler;

import com.centanet.common.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 9:57
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    Logger logger = LoggerFactory.getLogger(getClass());

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception exception) {
        logger.error(exception.getMessage());
        return Result.error().msg("出现了异常，请联系相关人员");
    }

    @ExceptionHandler(NumberFormatException.class)
    @ResponseBody
    public Result error(NumberFormatException e) {
        logger.error(e.getMessage());
        return Result.error().msg("参数转换错误，请输入正确的类型");
    }

    @ExceptionHandler(NewsException.class)
    @ResponseBody
    public Result error(NewsException e) {
        logger.error(Arrays.toString(e.getException().getStackTrace()));
        return Result.error().code(e.getCode()).msg(e.getMsg());
    }

}
