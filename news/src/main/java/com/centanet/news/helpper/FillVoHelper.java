package com.centanet.news.helpper;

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
        Class<?> clazz = vo.getClass();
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

}
