package com.kuznetsov.frequentwordsanalyzer.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WordFrequencyConsoleInput {

    @NotBlank(message = "Путь к папке не может быть пустым")
    private String folderPath;

    @Min(value = 1, message = "Отсчетная длина слова должна быть больше 0")
    @NotNull(message = "Отсчетная длина не может быть пустой")
    private Integer refLength;

    @Min(value = 10, message = "Максимальное количество слов должно быть больше 9")
    @NotNull(message = "Максимальное количество слов не может быть пустым")
    private Integer maxWordCount;

}
