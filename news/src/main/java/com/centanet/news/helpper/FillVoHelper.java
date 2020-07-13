package com.centanet.news.helpper;

import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.ViewHistoryVO;

import java.lang.reflect.Field;
import java.util.Map;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/9 14:47
 * 用来填充VO 考虑利用反射写个工具类进行填充。目前就手动填充 2020年7月12日13:52:52【已经完成】
 *
 */
public class FillVoHelper {
    private FillVoHelper() {}

    /**
     * 目前只能处理String和Integer
     */
    public static void fillVo(Map<String,String> map, Object vo) throws IllegalAccessException {
        Class clazz = vo.getClass();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            // 首先观察map里面是否有这个域所要的值，如果有，进行获取
            String value = map.get(field.getName());
            if (value != null && (!"".equals(value.trim()))){
                field.setAccessible(true);
                // 判断域的类型，然后进行填充
                if (field.getType() == Integer.class) {
                    // 将数据填充到 vo对象的域里面
                    field.set(vo,Integer.valueOf(map.get(field.getName())));
                }
                if (field.getType() == String.class) {
                    field.set(vo, map.get(field.getName()));
                }
            }
        }
    }


    public static void fillArchivesVo(Map<String,String> paramMap, ArchivesVO archivesVO){
        /**
         * 平台
         */
        archivesVO.setPlatform(paramMap.get("platform"));
        /**
         * 城市
         */
        archivesVO.setCityEn(paramMap.get("cityen"));
        /**
         * 栏目id （typeid还是typeid2（2这个参数没用））
         */
        if (paramMap.get("typeid") != null && !"".equals(paramMap.get("typeid"))) {
            archivesVO.setTypeId(Integer.valueOf(paramMap.get("typeid")));
        }
        /** 标题  （模糊查询）
         *
         */
        if (paramMap.get("title") != null) {
            archivesVO.setTitle(paramMap.get("title"));
        }

        /** 来源 （模糊查询）
         *
         */
        if (paramMap.get("source") != null) {
            archivesVO.setSource(paramMap.get("source"));
        }

        /** 作者 （模糊查询）
         *
         */
        if (paramMap.get("writer") != null) {
            archivesVO.setWriter(paramMap.get("writer"));
        }

        /** 简介 （模糊查询）
         *
         */
        if (paramMap.get("description")!=null) {
            archivesVO.setDescription(paramMap.get("description"));
        }

        /** 当前第几页 （分页功能参数之一） 默认值为1
         *
         */
        if (paramMap.get("page") != null) {
            archivesVO.setPage(Integer.valueOf(paramMap.get("page")));
        }

        /** 页面大小 **（分页功能参数之一）** 默认值15
         *
         */
        if (paramMap.get("pagesize") != null) {
            archivesVO.setPageSize(Integer.valueOf(paramMap.get("pagesize")));
        }

        /**
         *  上下架状态参数。（默认值等于1）（1是上架） 默认值1
         */
        if (paramMap.get("upper")!=null) {
            archivesVO.setUpper(Integer.valueOf(paramMap.get("upper")));
        }

        /** 0:发布时间、1:更新时间、2:点击量 3:rank排序、不传默认为0    **（排序方式，估计还得写个动态查询）**
         *
         */
        if (paramMap.get("order") != null) {
            archivesVO.setOrder(Integer.valueOf(paramMap.get("order")));
        }

        /** 0:正序、1：倒序 ，不传默认1 （排序功能之一）
         *
         */
        if (paramMap.get("isdesc") != null) {
            archivesVO.setIsDesc(Integer.valueOf(paramMap.get("isdesc")));
        }
    }

    public static void fillArcTypeVO(Map<String,String> paramMap, ArcTypeVO arcTypeVO){
        arcTypeVO.setCityEn(paramMap.get("cityen"));
        arcTypeVO.setPlatform(paramMap.get("platform"));
        if (paramMap.get("id") != null) {
            arcTypeVO.setId(Integer.valueOf(paramMap.get("id")));
        }
        if (paramMap.get("agent") != null) {
            arcTypeVO.setAgent(paramMap.get("agent"));
        }
        if (paramMap.get("location") != null) {
            arcTypeVO.setLocation(paramMap.get("location"));
        }
    }

    public static void fillViewHistoryVO(Map<String, String> allParameterMap, ViewHistoryVO viewHistoryVO) {
        viewHistoryVO.setCityEn(allParameterMap.get("cityen"));
        viewHistoryVO.setPlatform(allParameterMap.get("platform"));
        if (allParameterMap.get("newsid") != null) {
            viewHistoryVO.setNewsId(Integer.valueOf(allParameterMap.get("newsid")));
        }
        if (allParameterMap.get("url") != null) {
            viewHistoryVO.setUrl(allParameterMap.get("url"));
        }
        if (allParameterMap.get("referer") != null) {
            viewHistoryVO.setReferer(allParameterMap.get("referer"));
        }
    }
}
