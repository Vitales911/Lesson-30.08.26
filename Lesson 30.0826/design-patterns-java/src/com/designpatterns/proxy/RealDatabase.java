package com.designpatterns.proxy;

public class RealDatabase implements DatabaseRequest {
    @Override
    public String executeQuery(String sql) {
        System.out.println("Идет тяжелый запрос в БД для: " + sql);
        return "Результат для [" + sql + "]";
    }
}