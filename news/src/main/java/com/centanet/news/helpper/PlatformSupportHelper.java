package com.centanet.news.helpper;

/**
 * @Author: wbliuxq
 * @Date: 2021/08/05
 */
public class PlatformSupportHelper {
    private static final String WAP = "wap";
    private static final String WECHAT = "wechat";
    private static final String IOS = "ios";
    private static final String PC = "pc";
    private static final String ANDROID = "android";

    private PlatformSupportHelper() {}

    public static boolean isPlatformSupport(String platform) {
        platform = platform.toLowerCase();
        return WAP.equals(platform)
                || WECHAT.equals(platform)
                || IOS.equals(platform)
                || PC.equals(platform)
                || ANDROID.equals(platform);
    }
}
