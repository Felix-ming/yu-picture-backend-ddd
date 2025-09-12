package com.yupi.yupicturebackend.manager.cache;


import org.springframework.stereotype.Service;

@Service
public class CaffeineCache extends CacheMutiTemplate{

    @Override
    public String get(String cacheKey) {
        String cacheValue = LOCAL_CACHE.getIfPresent(cacheKey);
        return cacheValue;
    }
    @Override
    public void set(String cacheKey, String cacheValue) {
        LOCAL_CACHE.put(cacheKey, cacheValue);
    }
}
