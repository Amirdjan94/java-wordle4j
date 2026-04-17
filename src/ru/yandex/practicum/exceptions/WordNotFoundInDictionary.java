package ru.yandex.practicum.exceptions;

public class WordNotFoundInDictionary extends GameProcessingException {

    public WordNotFoundInDictionary(String message) {
        super(message);
    }
}
