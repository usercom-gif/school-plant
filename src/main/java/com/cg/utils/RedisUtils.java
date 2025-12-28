package com.cg.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisUtils {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 保存 key-value 数据到 Redis
     *
     * @param key   Redis 的 key
     * @param value Redis 的 value
     */
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 保存 key-value 数据到 Redis，并设置过期时间
     *
     * @param key      Redis 的 key
     * @param value    Redis 的 value
     * @param timeout  过期时间
     * @param timeUnit 时间单位
     */
    public void set(String key, Object value, long timeout, TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
    }

    /**
     * 根据 key 获取 Redis 中的值
     *
     * @param key Redis 的 key
     * @return 返回存储的值
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 删除指定 key 的数据
     *
     * @param key Redis 的 key
     * @return 是否删除成功
     */
    public boolean delete(String key) {
        return Boolean.TRUE.equals(redisTemplate.delete(key));
    }

    /**
     * 设置 key 的过期时间
     *
     * @param key      Redis 的 key
     * @param timeout  过期时间
     * @param timeUnit 时间单位
     * @return 是否设置成功
     */
    public boolean expire(String key, long timeout, TimeUnit timeUnit) {
        return Boolean.TRUE.equals(redisTemplate.expire(key, timeout, timeUnit));
    }

    /**
     * 获取 key 的剩余过期时间
     *
     * @param key Redis 的 key
     * @param timeUnit 时间单位
     * @return 剩余时间，若为永久有效，则返回 -1
     */
    public long getExpire(String key, TimeUnit timeUnit) {
        Long expire = redisTemplate.getExpire(key, timeUnit);
        return expire == null ? -1 : expire;
    }

    /**
     * 判断 key 是否存在
     *
     * @param key Redis 的 key
     * @return 是否存在
     */
    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}
