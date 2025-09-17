package com.kuznetsov.frequentwordsanalyzer.service.impl;

import com.kuznetsov.frequentwordsanalyzer.service.StringExtractor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class RegexStringExtractor implements StringExtractor {

    private static final Pattern WORD = Pattern.compile("\\p{L}+(?:['-]\\p{L}+)*",
            Pattern.UNICODE_CHARACTER_CLASS);

    @Override
    public List<String> extract(String text) {
        List<String> out = new ArrayList<>();
        if (text == null || text.isEmpty()) return out;
        Matcher m = WORD.matcher(text);
        while (m.find()) {
            out.add(m.group());
        }
        return out;
    }
}
