package hdc.edu.cn.common;

/**
 * 返回状态码
 */
public class HttpStatus {
    public static final int SUCCESS = 200; //操作成功
    public static final int BAD_REQUEST = 400; //参数列表错误（缺少参数或格式不匹配）
    public static final int UNAUTHORIZED = 401; //未授权
    public static final int FORBIDDEN = 403; //访问受限，授权过期
    public static final int NOT_FOUND = 404; //资源、服务未找到
    public static final int UNSUPPORTED_TYPE = 415; //不支持的数据、媒体类型
    public static final int ERROR = 500; //系统内部错误
    public static final int WARN = 601; //系统警告消息
}
