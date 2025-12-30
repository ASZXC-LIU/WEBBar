package hdc.edu.cn.common;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import hdc.edu.cn.utils.ThreadLocalUtils;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MyMetaObjectHandler implements MetaObjectHandler {
    /**
     * 插入操作，自动填充
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        metaObject.setValue("createTime", LocalDateTime.now());
        metaObject.setValue("updateTime",LocalDateTime.now());
        this.strictInsertFill(metaObject, "addedTime", LocalDateTime.class, LocalDateTime.now());
        metaObject.setValue("createUser", ThreadLocalUtils.getCurrentId());
        metaObject.setValue("updateUser",ThreadLocalUtils.getCurrentId());
    }
    /**
     * 更新操作，自动填充
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        long id = Thread.currentThread().getId();
        metaObject.setValue("updateTime",LocalDateTime.now());
        metaObject.setValue("updateUser",ThreadLocalUtils.getCurrentId());
    }
}
