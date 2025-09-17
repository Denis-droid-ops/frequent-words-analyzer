package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.service.FileReader;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.stream.Stream;

@Component
public class NioFileReader implements FileReader {

    public Stream<String> readLines(File file) throws IOException {
        return Files.lines(file.toPath(), StandardCharsets.UTF_8);
    }
}
