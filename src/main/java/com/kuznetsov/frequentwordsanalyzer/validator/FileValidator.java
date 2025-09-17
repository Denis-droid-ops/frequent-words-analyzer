package com.kuznetsov.frequentwordsanalyzer.validator;

import com.kuznetsov.frequentwordsanalyzer.service.FileProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class FileValidator implements Validator<File> {

    private final FileProvider fileProvider;

    @Autowired
    public FileValidator(FileProvider fileProvider) {
        this.fileProvider = fileProvider;
    }

    @Override
    public boolean isValid(File folder) {
        if (!folder.exists()) {
            System.out.println("Указанный путь не существует!");
            return false;
        }

        if (!folder.isDirectory()) {
            System.out.println("Указанный путь не является папкой!");
            return false;
        }

        File[] files = fileProvider.getFolderFiles(folder);
        if (files == null || files.length == 0) {
            System.out.println("Нет текстовых файлов в папке!");
            return false;
        }
        return true;
    }
}
