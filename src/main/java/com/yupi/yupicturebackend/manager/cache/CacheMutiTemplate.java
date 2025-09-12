package com.yupi.yupicturebackend.manager.cache;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.thoughtworks.xstream.mapper.Mapper;
import com.yupi.yupicturebackend.model.dto.picture.PictureQueryRequest;
import com.yupi.yupicturebackend.model.dto.picture.PictureUploadRequest;
import com.yupi.yupicturebackend.model.entity.Picture;
import com.yupi.yupicturebackend.model.vo.PictureVO;
import com.yupi.yupicturebackend.service.PictureService;
import org.springframework.data.redis.core.StringRedisTemplate;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

public abstract class CacheMutiTemplate {

    @Resource
    public StringRedisTemplate stringRedisTemplate;

    @Resource
    private PictureService pictureService;

    //caffeine
    public static final Cache<String, String> LOCAL_CACHE = Caffeine.newBuilder()
            .maximumSize(1000)
            // 缓存5分钟后移除
            .expireAfterWrite(5L, TimeUnit.MINUTES)
            .build();

    public abstract String get(String cacheKey);

    public abstract void set(String cacheKey, String cacheValue);

}
