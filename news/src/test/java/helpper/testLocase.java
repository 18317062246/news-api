package helpper;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/9 9:28
 */
public class testLocase {
    @Test
    public void run() {
        String str = "HHHHHh";
        System.out.println(str.toLowerCase());
        System.out.println(str);

        Map<String,String> map = new HashMap<>();
        System.out.println(map.size());
        System.out.println(map.get("bcz"));
    }
}
