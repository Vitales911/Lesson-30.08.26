package com.designpatterns.adapter;

public class LegacyLogger {
    public void oldSystemWrite(String text, String level) {
        System.out.println("[" + level + "] " + text);
    }
}