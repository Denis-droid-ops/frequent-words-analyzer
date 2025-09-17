package com.kuznetsov.frequentwordsanalyzer.exception.handler;

public interface ExceptionHandler {
    void handle(Runnable task);
}
