package com.kuznetsov.frequentwordsanalyzer.service;

import java.io.File;

public interface FileProvider {
    File getFile(String folderPath);
    File[] getFolderFiles(File folder);
}
