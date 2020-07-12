package com.centanet.news.helpper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author 邓天天
 * @date 2020/7/12 14:39
 */
class RequestHelperTest {

    @Test
    void verifyCityOrPlatform() {
        String city = "tj";
        String platform = "ios";
        if (RequestHelper.verifyCityOrPlatform(city,platform).equals(""))
        System.out.println(1);
    }
}