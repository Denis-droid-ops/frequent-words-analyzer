package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.service.FileProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
@RequiredArgsConstructor
public class TextFileProvider implements FileProvider {

    @Override
    public File getFile(String folderPath) {
        return new File(folderPath);
    }

    @Override
    public File[] getFolderFiles(File folder) {
        return folder.listFiles((dir, name) -> name.endsWith(".txt"));
    }
}
