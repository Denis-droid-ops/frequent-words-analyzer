package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.dto.WordFilter;
import com.kuznetsov.frequentwordsanalyzer.service.StringAggregator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WordAggregator implements StringAggregator<WordFilter> {

    private final Map<String, Integer> wordCounter = new ConcurrentHashMap<>();

    @Override
    public void add(String element) {
        wordCounter.merge(element, 1, Integer::sum);
    }

    @Override
    public void addAll(Collection<String> elements, WordFilter wordFilter) {
        if (wordFilter == null) throw new IllegalStateException("Word filter is null");
        for (String element : elements) {
            if (doFilter(element, wordFilter)) {
                add(element.toLowerCase());
            }
        }
    }

    @Override
    public Map<String, Integer> getTop(int limit) {
        return wordCounter.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    private boolean doFilter(String element, WordFilter wordFilter) {
        return element.length() > wordFilter.refLength();
    }
}
