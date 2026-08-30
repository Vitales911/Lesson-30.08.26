package com.designpatterns.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachedDatabaseProxy implements DatabaseRequest {
    private final RealDatabase realDatabase = new RealDatabase();
    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String executeQuery(String sql) {
        if (cache.containsKey(sql)) {
            System.out.println("Proxy: Возвращаем результат из КЭША для: " + sql);
            return cache.get(sql);
        }
        String result = realDatabase.executeQuery(sql);
        cache.put(sql, result);
        return result;
    }
}