package hdc.edu.cn.utils;

public class StringUtils extends org.apache.commons.lang.StringUtils {
    /**
     * 判断一个对象是否为空
     *
     * @param object
     * @return
     */
    public static boolean isNull(Object object) {
        return object == null;
    }

    /**
     * 判断一个对象是否非空
     *
     * @param object
     * @return
     */
    public static boolean isNotNull(Object object) {
        return !isNull(object);
    }
}
