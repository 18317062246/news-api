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
     * 工具类，避免有人用这个new对象
     */
    private RequestHelper(){}
    /**
     * 获取连接里面的的参数
     */
    public static Map<String,String> getParameterMap(HttpServletRequest request) {
        Enumeration<String> keys = request.getParameterNames();
        // 存放进过处理后的参数 ：将K小写
        Map<String,String> targetMap = new HashMap<>(16);
        String key = null;
        while (keys.hasMoreElements()) {
            key = keys.nextElement();
            targetMap.put(key.toLowerCase(),request.getParameter(key));
        }
        return targetMap;

    }
    /**
     * 获取请求头的参数
     */
    public static Map<String,String> getHeaderMap(HttpServletRequest request) {
        Enumeration<String> heads = request.getHeaderNames();
        String headName = null;
        Map<String,String> headerMap = new HashMap<>(16);
        while (heads.hasMoreElements()){
            headName = heads.nextElement();
            headerMap.put(headName.toLowerCase(),request.getHeader(headName));
        }
        return headerMap;
    }

    /**
     * 获取城市
     * 方法已经过时。考虑进行剔除
     */
    @Deprecated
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
     * 这个方法现在其实已经过时了。可以考虑进行剔除
     */
    @Deprecated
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
     * 这只是个工具类。不应该做太多的业务操作
     * 将返回值定义为String就好了
     */
    public static String verifyCityOrPlatform(String city, String platform){
        StringBuilder sb = new StringBuilder();
        if (city == null) {
            sb.append("参数错误1：请在请求头或者参数中填充城市“cityEn”参数");
        }
        if (platform ==null ) {
            sb.append("参数错误2：请检查是否在请求头或者参数列表中填充平台“platform”参数");
        }
        if (platform != null) {
            if (!PlatformSupportHelper.isPlatformSupport(platform)) {
                sb.append("该平台不支持：目前仅支持wap,ios,wechat,pc 平台");
            }
        }

        return sb.toString();
    }

    /**
     * 获取请求头和参数列表的所有参数。将K小写，返回到一个map里面
     * @param request
     * @return
     */

    public static Map<String,String> getAllParameterMap(HttpServletRequest request) {
        /**
         * 分别先获取对象头和参数列表里面的参数
         */
        Map<String,String> paramMap = RequestHelper.getParameterMap(request);
        Map<String,String> headMap = RequestHelper.getHeaderMap(request);
        // 进行合并
        paramMap.putAll(headMap);
        return paramMap;
    }


}
