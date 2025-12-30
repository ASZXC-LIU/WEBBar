package hdc.edu.cn.utils;

/**
 * ThreadLocal工具类
 */
public class ThreadLocalUtils {
    /**
     * 提供ThreadLocal对象
     */
    private static ThreadLocal<Long> threadLocal = new ThreadLocal<>();
    private static final ThreadLocal THREAD_LOCAL = new ThreadLocal();

    /**
     * 设置值
     */
    public static void setCurrentId(Long id) {
        threadLocal.set(id);
    }

    /**
     * 获取值
     */
    public static Long getCurrentId() {
        return threadLocal.get();
    }

    //根据键获取值
    public static <T> T get(){
        return (T) THREAD_LOCAL.get();
    }

    //存储键值对
    public static void set(Object value){
        THREAD_LOCAL.set(value);
    }

    /**
     * 清除ThreadLocal对象，防止内存泄漏
     */
    public static void remove() {
        threadLocal.remove();
    }
}