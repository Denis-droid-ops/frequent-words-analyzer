package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.service.FileReader;
import com.kuznetsov.frequentwordsanalyzer.service.StringExtractor;
import com.kuznetsov.frequentwordsanalyzer.service.StringFileProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class TextFileProcessor implements StringFileProcessor {

    private final FileReader fileReader;
    private final StringExtractor stringExtractor;

    public List<String> process(File file) {
        List<String> words = new ArrayList<>();
        try (Stream<String> lines = fileReader.readLines(file)) {
            lines.forEach(line ->
                    words.addAll(stringExtractor.extract(line))
            );
            return words;
        } catch (IOException e) {
            throw new RuntimeException("File processing error " + file.getName(), e);
        }
    }
}

