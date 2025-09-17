package com.kuznetsov.frequentwordsanalyzer.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "frequent-word-app.file")
public class FileProperties {

    private String folderPath;
}
