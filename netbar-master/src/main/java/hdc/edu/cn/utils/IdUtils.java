package hdc.edu.cn.utils;

import java.util.UUID;

/**
 * ID生成工具类
 */
public class IdUtils {
    /**
     * 获取随机UUID
     * @return
     */
    public static String randomUUID(){
        return UUID.randomUUID().toString();
    }
    /**
     * 去掉横线后的简化UUID
     * @return
     */
//    public static String simpleUUID(){
//        return UUID
//    }
    public static void main(String[] args) {
        System.out.println(IdUtils.randomUUID());
    }
}
