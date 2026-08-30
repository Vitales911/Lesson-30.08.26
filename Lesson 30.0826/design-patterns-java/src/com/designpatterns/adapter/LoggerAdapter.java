package com.designpatterns.adapter;

public class LoggerAdapter implements ModernLogger {
    private final LegacyLogger legacyLogger;

    public LoggerAdapter(LegacyLogger legacyLogger) {
        this.legacyLogger = legacyLogger;
    }

    @Override
    public void logInfo(String message) {
        legacyLogger.oldSystemWrite(message, "INFO");
    }
}