package com.kuznetsov.frequentwordsanalyzer;

import com.kuznetsov.frequentwordsanalyzer.command.Command;
import com.kuznetsov.frequentwordsanalyzer.config.FileProperties;
import com.kuznetsov.frequentwordsanalyzer.config.WordProperties;
import com.kuznetsov.frequentwordsanalyzer.exception.handler.ExceptionHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableConfigurationProperties({WordProperties.class, FileProperties.class})
@RequiredArgsConstructor
public class FrequentWordsAnalyzerApplication implements CommandLineRunner {

    private final Command command;
    private final ExceptionHandler exceptionHandler;

    public static void main(String[] args) {
        SpringApplication.run(FrequentWordsAnalyzerApplication.class, args);
    }

    @Override
    public void run(String... args) {
        exceptionHandler.handle(command::execute);
    }

}
