package com.kuznetsov.frequentwordsanalyzer.service;

import com.kuznetsov.frequentwordsanalyzer.dto.StringFilter;

import java.util.Collection;
import java.util.Map;

public interface StringAggregator<T extends StringFilter> {
    void add(String element);
    void addAll(Collection<String> elements, T filter);
    Map<String, Integer> getTop(int limit);
}
