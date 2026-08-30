package com.designpatterns.proxy;

public interface DatabaseRequest {
    String executeQuery(String sql);
}