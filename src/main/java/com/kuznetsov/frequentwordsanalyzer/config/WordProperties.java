package com.kuznetsov.frequentwordsanalyzer.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "frequent-word-app")
public class WordProperties {

    private Integer maxWordCount;
    private WordFilter wordFilter;

    @Getter
    @Setter
    public static class WordFilter {
        private Integer refLength;
    }
}
