package com.demo.shardingsphere.guava;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.cache.RemovalListener;

import java.time.Duration;
import java.util.concurrent.ExecutionException;

/**
 * @author Administrator
 */
public class LoadingCacheTest {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        LoadingCache<Integer, Long> cacheMap = CacheBuilder.newBuilder().initialCapacity(10)
                .concurrencyLevel(10)
                .expireAfterAccess(Duration.ofSeconds(10))
                .weakValues()
                .recordStats()
                .removalListener((RemovalListener<Integer, Long>) notification -> System.out.println(notification.getValue()))
                .build(new CacheLoader<Integer, Long>() {
                    @Override
                    public Long load(Integer key) throws Exception {
                        return System.currentTimeMillis();
                    }
                });
        System.out.println(cacheMap.get(1));
        Thread.sleep(5);
        System.out.println(cacheMap.get(1));
        Thread.sleep(11);
        System.out.println(cacheMap.get(1));
    }
}
