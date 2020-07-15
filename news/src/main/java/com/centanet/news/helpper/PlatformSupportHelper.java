package com.centanet.news.helpper;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/6 16:16
 */
public class PlatformSupportHelper {
    private static final String WAP ="wap";
    private static final String WECHAT = "wechat";
    private static final String IOS = "ios";
    private static final String PC = "pc";

    private PlatformSupportHelper() {}

    public static boolean isPlatformSupport(String platform){
        platform = platform.toLowerCase();
        return WAP.equals(platform) || WECHAT.equals(platform) || IOS.equals(platform) || PC.equals(platform);
    }
}
