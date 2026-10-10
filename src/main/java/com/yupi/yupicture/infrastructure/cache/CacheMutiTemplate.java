package com.yupi.yupicture.infrastructure.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.yupi.yupicture.application.service.PictureApplicationService;
import org.springframework.data.redis.core.StringRedisTemplate;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

public abstract class CacheMutiTemplate {

    @Resource
    public StringRedisTemplate stringRedisTemplate;

    @Resource
    private PictureApplicationService pictureApplicationService;

    //caffeine
    public static final Cache<String, String> LOCAL_CACHE = Caffeine.newBuilder()
            .maximumSize(1000)
            // 缓存5分钟后移除
            .expireAfterWrite(5L, TimeUnit.MINUTES)
            .build();

    public abstract String get(String cacheKey);

    public abstract void set(String cacheKey, String cacheValue);

}
