package com.designpatterns.chain;

public class SpamFilter extends Handler {
    @Override
    public boolean handle(String message) {
        if (message.toLowerCase().contains("купи крипту")) {
            System.out.println("SpamFilter: Сообщение заблокировано как спам.");
            return false;
        }
        return next == null || next.handle(message);
    }
}