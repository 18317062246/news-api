package com.centanet.news.helpper;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

@Slf4j
public class LoggerHelper {
    public static void logInfo(HttpServletRequest request) {
        log.info("url: {}", request.getRequestURL());
        log.info("host: {}", request.getRemoteHost());
        Map<String, String> parmMap = new HashMap<>();
        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String next = parameterNames.nextElement();
            String parameter = request.getParameter(next);
            parmMap.put(next, parameter);
        }
        if (Objects.nonNull(parmMap)) {
            Gson gson = new Gson();
            String s = gson.toJson(parmMap);
            log.info("parm: {}",s);
        }else{
            log.info("parm: null");
        }
        Map<String, String> headerMap = Maps.newHashMap();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String s = headerNames.nextElement();
            String header = request.getHeader(s);
            headerMap.put(s, header);
        }
        if (Objects.nonNull(headerMap)) {
            Gson gson = new Gson();
            String s = gson.toJson(headerMap);
            log.info("header: {}",s);
        }else{
            log.info("header: null");
        }

        
    }
    public static void logError(HttpServletRequest request) {
        log.error("url: {}", request.getRequestURL());
        log.error("host: {}", request.getRemoteHost());
        Map<String, String> parmMap = new HashMap<>();
        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String next = parameterNames.nextElement();
            String parameter = request.getParameter(next);
            parmMap.put(next, parameter);
        }
        if (Objects.nonNull(parmMap)) {
            Gson gson = new Gson();
            String s = gson.toJson(parmMap);
            log.error("parm: {}",s);
        }else{
            log.error("parm: null");
        }
        Map<String, String> headerMap = Maps.newHashMap();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String s = headerNames.nextElement();
            String header = request.getHeader(s);
            headerMap.put(s, header);
        }
        if (Objects.nonNull(headerMap)) {
            Gson gson = new Gson();
            String s = gson.toJson(headerMap);
            log.error("header: {}",s);
        }else{
            log.error("header: null");
        }


    }
}
