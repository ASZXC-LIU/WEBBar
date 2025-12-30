package hdc.edu.cn.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisCache {
    @Autowired
    public RedisTemplate redisTemplate;


 }
