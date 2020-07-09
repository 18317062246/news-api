package com.centanet.news.helpper;

import com.centanet.common.Result;

import javax.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/9 9:16
 * 这个工具类的目的是提取出请求里面的 链接的参数 以及请求头的参数
 */
public class RequestHelper {
    /**
     * 获取链接的参数
     */
    public static Map<String,String> getParameterMap(HttpServletRequest request) {
        Map<String,String[]> parameterMap = request.getParameterMap();
        // 存放进过处理后的参数 ：将K小写
        Map<String,String> targetMap = new HashMap<>(parameterMap.size());

        if (parameterMap.size() == 0){
            return targetMap;
        }
        Set<String> keySet = parameterMap.keySet();
        for (String str  : keySet) {
            targetMap.put(str.toLowerCase(),request.getParameter(str));
        }

        return targetMap;
    }
    /**
     * 获取请求头的参数
     */
    public static Map<String,String> getHeaderMap(HttpServletRequest request) {
        Enumeration<String> heads = request.getHeaderNames();
        String headName = null;

        Map<String,String> headerMap = new HashMap<>();

        while (heads.hasMoreElements()){
            headName = heads.nextElement();
            headerMap.put(headName.toLowerCase(),request.getHeader(headName));
        }

        return headerMap;
    }

    /**
     * 获取城市
     */
    public static String getCity(Map<String, String> pMap,Map<String,String> hMap){
        String cityEn = "cityen";
        if (pMap.get(cityEn) != null){
            return pMap.get(cityEn);
        }
        if (hMap.get(cityEn) != null) {
            return hMap.get(cityEn);
        }
        return null;
    }

    /**
     * 获取平台
     */
    public static String getPlatform(Map<String, String> pMap,Map<String,String> hMap){
        String platform = "platform";
        if (pMap.get(platform)!=null){
            return pMap.get(platform).toLowerCase();
        }
        if (hMap.get(platform)!=null){
            return hMap.get(platform).toLowerCase();
        }
        return null;
    }

    /**
     * 验证平台或者城市
     */
    public static Result verifyCityOrPlatform(String city, String platform){
        if (city == null) {
            return Result.error().msg("参数错误：请在请求头或者参数中填充城市“cityEn”参数");
        }
        if (platform ==null ) {
            return Result.error().msg("参数错误：请检查是否在请求头或者参数列表中填充平台“platform”参数");
        }
        if (!PlatformSupportHelper.isPlatformSupport(platform)) {
            return Result.error().msg("该平台不支持：目前仅支持wap,ios,wechat,pc 平台");
        }

        return null;
    }

    public static Map<String,String> getAllParameterMap(HttpServletRequest request) {
        /**
         * 先获取对象头和参数列表里面的参数
         */
        String cityEn = "cityen";
        String platform = "platform";
        Map<String,String> paramMap = RequestHelper.getParameterMap(request);
        Map<String,String> headMap = RequestHelper.getHeaderMap(request);

        // 将参数汇总到 一个Map
        if (headMap.get(cityEn) != null) {
            // 城市
            paramMap.put(cityEn,headMap.get(cityEn).toLowerCase());
        }
        if (headMap.get(platform) != null) {
            // 平台
            paramMap.put(platform,headMap.get(platform).toLowerCase());
        }
        return paramMap;
    }
}
