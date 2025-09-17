package com.kuznetsov.frequentwordsanalyzer.service;

import java.io.File;
import java.util.List;

public interface StringFileProcessor {
    List<String> process(File file);
}
