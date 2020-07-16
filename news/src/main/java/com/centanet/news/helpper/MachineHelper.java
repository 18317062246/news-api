package com.centanet.news.helpper;

import com.centanet.news.handler.NewsException;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/16 8:43
 */
public class MachineHelper {

    private MachineHelper() {}

    public static String getMachineName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            throw new NewsException(413,"获取机器名字出现异常",e);
        }
    }
}
