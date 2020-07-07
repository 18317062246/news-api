package com.centanet.news.handler;

import com.centanet.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 9:57
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception exception) {
        exception.printStackTrace();
        return Result.error().msg("出现了异常，请联系相关人员");
    }
}
