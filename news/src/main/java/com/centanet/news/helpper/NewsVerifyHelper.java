package com.centanet.news.helpper;

import com.centanet.news.handler.NewsException;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/14 10:38
 */
public class NewsVerifyHelper {
    private NewsVerifyHelper() {}

    /**
     * 进行验证的预处理：每个controller接受的1. 参数都要进行转化。2. 验证城市和平台是否合格
     * 减少冗余代码 进行预处理
     * @param request 请求带来的httpservletrequest参数
     * @param object 目标对象
     * @return 返回错误信息
     */
    public static String myPretreatment(HttpServletRequest request,Object object) {
        Map<String,String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 先验证城市，平台参数是否合格
        String result = RequestHelper.basicVerify(allParameterMap);
        if (!"".equals(result)) {
            return result;
        }
        // 再进行填充参数填充
        try {
            // Vo转化
            FillVoHelper.fillVo(allParameterMap,object);
        } catch (IllegalAccessException e) {
            throw  new NewsException(412,"参数转化出错,请检查是否有异常参数。出错的类为FillVoHelper",e);
        }
        // 若一切正常 返回空
        return null;

    }
}
