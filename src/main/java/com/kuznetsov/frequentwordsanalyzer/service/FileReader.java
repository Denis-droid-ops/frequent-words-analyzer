package com.kuznetsov.frequentwordsanalyzer.service;

import java.io.File;
import java.io.IOException;
import java.util.stream.Stream;

public interface FileReader {
    Stream<String> readLines(File file) throws IOException;
}
