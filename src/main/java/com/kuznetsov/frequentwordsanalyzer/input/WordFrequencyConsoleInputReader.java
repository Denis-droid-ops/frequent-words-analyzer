package com.kuznetsov.frequentwordsanalyzer.input;

import com.kuznetsov.frequentwordsanalyzer.config.FileProperties;
import com.kuznetsov.frequentwordsanalyzer.config.WordProperties;
import com.kuznetsov.frequentwordsanalyzer.dto.WordFrequencyConsoleInput;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class WordFrequencyConsoleInputReader implements ConsoleInputReader<WordFrequencyConsoleInput> {

    private final WordProperties wordProperties;
    private final FileProperties fileProperties;

    @Override
    public WordFrequencyConsoleInput readInput() {
        Scanner scanner = new Scanner(System.in);
        WordFrequencyConsoleInput input = new WordFrequencyConsoleInput();

        InputState state = InputState.FOLDER;
        while (state != InputState.DONE) {
            switch (state) {
                case FOLDER -> {
                    input.setFolderPath(ask(scanner,
                            "Введите путь к папке",
                            fileProperties.getFolderPath(),
                            Function.identity()));
                    state = InputState.REF_LENGTH;
                }
                case REF_LENGTH -> {
                    input.setRefLength(ask(scanner,
                            "Введите длину слова",
                            wordProperties.getWordFilter().getRefLength(),
                            this::parseIntSafe));
                    state = InputState.MAX_WORD_COUNT;
                }
                case MAX_WORD_COUNT -> {
                    input.setMaxWordCount(ask(scanner,
                            "Введите максимальное количество слов",
                            wordProperties.getMaxWordCount(),
                            this::parseIntSafe));
                    state = InputState.DONE;
                }
            }
        }
        return input;
    }

    private <T> T ask(Scanner scanner, String prompt, T defaultValue, Function<String, T> parser) {
        System.out.println("");
        System.out.printf("%s (Enter для значения по умолчанию)%nПо умолчанию: %s%n", prompt, defaultValue);
        String line = scanner.nextLine();
        T parsed = (line.isBlank() ? null : parser.apply(line));
        return parsed != null ? parsed : defaultValue;
    }

    private Integer parseIntSafe(String raw) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            System.out.println("Некорректное число, используем значение по умолчанию");
            return null;
        }
    }
}