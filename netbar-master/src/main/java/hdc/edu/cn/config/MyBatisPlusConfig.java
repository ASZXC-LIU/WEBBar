package hdc.edu.cn.config;

import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;

@Configuration
@MapperScan("hdc.edu.cn.mapper") // 替换为你的 Mapper 包路径，自动创建它们的代理对象。
public class MyBatisPlusConfig {
       //分页插件
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        return interceptor;
    }


}
