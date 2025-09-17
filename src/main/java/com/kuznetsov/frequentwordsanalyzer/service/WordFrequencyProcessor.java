package com.kuznetsov.frequentwordsanalyzer.service;

import com.kuznetsov.frequentwordsanalyzer.dto.StringFilter;

import java.io.File;
import java.util.Map;

public interface WordFrequencyProcessor<T extends StringFilter> {
    Map<String, Integer> process(File[] files, int maxWordsCount, T filter);
}
