package com.yupi.yupicture.infrastructure.cache;

import cn.hutool.core.util.RandomUtil;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisCache extends CacheMutiTemplate{
    @Override
    public String get(String cacheKey) {
        ValueOperations<String,String> opsForValue= stringRedisTemplate.opsForValue();
        return opsForValue.get(cacheKey);
    }

    @Override
    public void set(String cacheKey, String cacheValue) {
        ValueOperations<String,String> opsForValue= stringRedisTemplate.opsForValue();
        //设置过期时间
        int cacheExpireTime = 300+ RandomUtil.randomInt(0,300);
        opsForValue.set(cacheKey, cacheValue, cacheExpireTime, TimeUnit.SECONDS);
    }
}
