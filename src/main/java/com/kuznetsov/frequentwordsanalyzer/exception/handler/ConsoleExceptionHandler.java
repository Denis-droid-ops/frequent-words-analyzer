package com.kuznetsov.frequentwordsanalyzer.exception.handler;

import com.kuznetsov.frequentwordsanalyzer.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class ConsoleExceptionHandler implements ExceptionHandler {

    @Override
    public void handle(Runnable task) {
        while (true) {
            try {
                task.run();
                break;
            } catch (ValidationException e) {
                System.out.println("Validation error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " +
                        e.getMessage() + "; CAUSE: " + e.getCause());
            }
        }
    }
}
