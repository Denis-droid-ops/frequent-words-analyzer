package com.kuznetsov.frequentwordsanalyzer.validator;

public interface Validator<T> {
    boolean isValid(T objectToValidate);
}
