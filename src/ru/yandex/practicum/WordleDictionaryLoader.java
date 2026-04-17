package ru.yandex.practicum;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {
    String path;

    public WordleDictionaryLoader(String path) {
        this.path = path;
    }

    public WordleDictionary loadDictionary() throws IOException {
        WordleDictionary wordleDictionary = new WordleDictionary();
        try (FileReader fileReader = new FileReader(path, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(fileReader);) {
            while (bufferedReader.ready()) {
                String line = bufferedReader.readLine();
                wordleDictionary.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return wordleDictionary;
    }


}
