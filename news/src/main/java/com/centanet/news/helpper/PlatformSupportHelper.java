package com.centanet.news.helpper;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 16:16
 */
public class PlatformSupportHelper {
    public static boolean isPlatformSupport(String platform){
        platform = platform.toLowerCase();
        if ("wep".equals(platform) || "wechat".equals(platform) || "ios".equals(platform) || "pc".equals(platform)){
            return true;
        }
        return false;
    }
}
