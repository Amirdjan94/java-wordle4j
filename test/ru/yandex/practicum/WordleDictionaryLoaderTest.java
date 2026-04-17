package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class WordleDictionaryLoaderTest {

    @Test
    public void loadDictionarySuccessLoadWord() throws IOException {
        assertTrue(new WordleDictionaryLoader("words_ru.txt").loadDictionary().getWords().size() != 0);
    }

}
