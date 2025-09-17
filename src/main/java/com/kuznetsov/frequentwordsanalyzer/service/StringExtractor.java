package com.kuznetsov.frequentwordsanalyzer.service;

import java.util.List;

public interface StringExtractor {
    List<String> extract(String text);
}
