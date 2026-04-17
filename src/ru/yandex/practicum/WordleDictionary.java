package ru.yandex.practicum;

import ru.yandex.practicum.data.GameSettings;

import java.util.ArrayList;
import java.util.List;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    private List<String> words = new ArrayList<>();

    public List<String> getWords() {
        return words;
    }

    public void add(String newWord) {
        if (newWord.trim().length() == GameSettings.WORD_LENGTH) {
            words.add(newWord.toLowerCase().replace("ё", "е").trim());
        }
    }

    public boolean contains(String str) {
        return words.contains(str);
    }

}
