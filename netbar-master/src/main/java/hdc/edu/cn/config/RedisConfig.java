package hdc.edu.cn.config;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;

@Configuration
public class RedisConfig {
    @Bean
    @SuppressWarnings(value = {"unchecked","rawtypes"})
    //创建一个RedisTemplate对象
    public RedisTemplate<Object, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        //建新一个RedisTemplate对象（核心操作Redis的类）
        //绑定配置好的Redis链接工厂（链接Redis服务）
        RedisTemplate<Object, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory);

        //用于Java和json之间的转换
        ObjectMapper objectMapper = new ObjectMapper();
        //设置序列化器，将对象序列化为json字符串(当然是所有啊~不然Redis可能看不见
        objectMapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        //这里是添加类型信息，比如User对象什么的，确保从Redis反序列化回来知道是哪个类
        objectMapper.enableDefaultTyping(ObjectMapper.DefaultTyping.NON_FINAL);

        //Redis的JSON序列化工具，就是我把objectMapper传进去。
        Jackson2JsonRedisSerializer<Object> jsonRedisSerializer = new Jackson2JsonRedisSerializer<>(objectMapper, Object.class);

        //以后不管存key还是value，如果我没有特别指定就全部用这个JSON序列化来转换。
        template.setDefaultSerializer(jsonRedisSerializer);

        return template;
    }
}
