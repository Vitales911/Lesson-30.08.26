package com.designpatterns.chain;

public class ProfanityFilter extends Handler {
    @Override
    public boolean handle(String message) {
        if (message.toLowerCase().contains("дурак")) {
            System.out.println("ProfanityFilter: Обнаружена нецензурная лексика.");
            return false;
        }
        return next == null || next.handle(message);
    }
}