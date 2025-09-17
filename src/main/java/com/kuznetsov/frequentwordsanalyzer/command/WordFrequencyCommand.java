package com.kuznetsov.frequentwordsanalyzer.command;

import com.kuznetsov.frequentwordsanalyzer.dto.WordFilter;
import com.kuznetsov.frequentwordsanalyzer.dto.WordFrequencyConsoleInput;
import com.kuznetsov.frequentwordsanalyzer.exception.ValidationException;
import com.kuznetsov.frequentwordsanalyzer.input.ConsoleInputReader;
import com.kuznetsov.frequentwordsanalyzer.service.FileProvider;
import com.kuznetsov.frequentwordsanalyzer.service.impl.MultiThreadWordFrequencyProcessor;
import com.kuznetsov.frequentwordsanalyzer.validator.FileValidator;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class WordFrequencyCommand implements Command {

    private final FileValidator fileValidator;
    private final MultiThreadWordFrequencyProcessor multiThreadWordFrequencyProcessor;
    private final ConsoleInputReader<WordFrequencyConsoleInput> consoleInputReader;
    private final FileProvider fileProvider;
    private final Validator validator;

    @Override
    public void execute() {
        WordFrequencyConsoleInput input = consoleInputReader.readInput();
        Set<ConstraintViolation<WordFrequencyConsoleInput>> violations = validator.validate(input);
        if (!violations.isEmpty()) {
            violations.forEach(v -> System.out.println("Ошибка: " + v.getMessage()));
            throw new ValidationException("The entered data is not valid");
        }

        File folder = fileProvider.getFile(input.getFolderPath());
        if (!fileValidator.isValid(folder)) {
            throw new ValidationException("File folder validation is failed");
        }

        File[] textFiles = fileProvider.getFolderFiles(folder);
        Map<String, Integer> mostFrequentWords =
                multiThreadWordFrequencyProcessor.process(textFiles, input.getMaxWordCount(),
                        new WordFilter(input.getRefLength()));

        System.out.println();
        System.out.println("Итоговый список слов: ");
        mostFrequentWords.forEach((k, v) -> System.out.println(k + " = " + v));
    }
}
