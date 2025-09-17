package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.dto.WordFilter;
import com.kuznetsov.frequentwordsanalyzer.service.StringAggregator;
import com.kuznetsov.frequentwordsanalyzer.service.StringFileProcessor;
import com.kuznetsov.frequentwordsanalyzer.service.WordFrequencyProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class MultiThreadWordFrequencyProcessor implements WordFrequencyProcessor<WordFilter> {
    private final StringFileProcessor stringFileProcessor;
    private final StringAggregator<WordFilter> stringAggregator;
    private final ExecutorService executorService =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);

    @Override
    public Map<String, Integer> process(File[] files, int maxWordsCount, WordFilter wordFilter) {
        List<? extends Future<?>> futures = Arrays.stream(files)
                .map(file -> executorService.submit(() ->
                        stringAggregator.addAll(stringFileProcessor.process(file), wordFilter)))
                .toList();

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("File processing interrupted", e);
            } catch (ExecutionException e) {
                throw new RuntimeException("Error in file processing task", e.getCause());
            }
        }

        executorService.shutdown();
        return stringAggregator.getTop(maxWordsCount);
    }
}
