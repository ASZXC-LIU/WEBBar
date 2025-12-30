package hdc.edu.cn.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;

public class OssClientUtil {
    private static final String ENDPOINT = "oss-cn-beijing.aliyuncs.com";
    private static final String ACCESS_KEY_ID = "LTAI5tQKYnaGi66F6VtDSz1N";
    private static final String ACCESS_KEY_SECRET = "xVNy9Juf1yNyr60yyxKtiICcti9Fdp";
    private static final String BUCKET_NAME = "YEYI1";

    public static OSS getClient() {
        return new OSSClientBuilder().build(ENDPOINT, ACCESS_KEY_ID, ACCESS_KEY_SECRET);
    }
}
