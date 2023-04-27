package com.centanet.news.handler;

import com.centanet.common.Result;
import com.centanet.news.helpper.LoggerHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;


/**
 * @Author: wbdengtt
 * @Date: 2020/7/7 9:57
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    Logger logger = LoggerFactory.getLogger(getClass());

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception exception, HttpServletRequest request) {
        logger.error("url: {}", request.getRequestURL());
        logger.error(exception.getMessage());
        LoggerHelper.logError(request);
        Class<? extends Exception> aClass = exception.getClass();
        logger.error(aClass.toString());
        if (exception.getCause() != null) {
            Throwable cause = exception.getCause();
            logger.error("root exception:");
            printStack4Exception(cause.getStackTrace());
        }else{
            printStack4Exception(exception.getStackTrace());
        }
        return Result.error().msg("出现了异常，请联系相关人员");
    }

    private void printStack4Exception(StackTraceElement[] stackTrace2) {

        StackTraceElement[] stackTrace = stackTrace2;
        for (StackTraceElement ele : stackTrace) {
            logger.error(ele.toString());
        }
    }

    @ExceptionHandler(NumberFormatException.class)
    @ResponseBody
    public Result error(NumberFormatException e,HttpServletRequest request) {
        logger.error("url: {}", request.getRequestURL());
        logger.error(e.getMessage());
        return Result.error().msg("参数转换错误，请输入正确的类型");
    }

    @ExceptionHandler(NewsException.class)
    @ResponseBody
    public Result error(NewsException e,HttpServletRequest request) {
        logger.error("url: {}", request.getRequestURL());
        logger.error("Log this: {}", e.getException().getMessage());
        return Result.error().code(e.getCode()).msg(e.getMsg());
    }

}
