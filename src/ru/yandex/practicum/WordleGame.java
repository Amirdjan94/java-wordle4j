package ru.yandex.practicum;

import ru.yandex.practicum.exceptions.IncorrectFormatWord;
import ru.yandex.practicum.exceptions.WordNotFoundInDictionary;

import java.io.PrintWriter;
import java.util.*;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    private String answer;

    private int steps;

    private WordleDictionary dictionary;
    private PrintWriter printLog;

    private HashMap<Character, Integer> rightlyCharMap = new HashMap<>(); // Мапа для хранения угаданных букв с их месторасположением
    private List<String> usersAttemptList = new ArrayList<>(); // Лист, со всеми словами/попытками пользователя
    private List<Character> existingChar = new ArrayList<>(); // Лист с символами, которые есть в загаданном слове
    private List<Character> notExistingChar = new ArrayList<>(); // Лист с симоволами, которых нет в загаданном слове
    private List<String> helperDictionary;
    private int currentSteps = 0; // Количество попыток пользователя

    public WordleGame(WordleDictionary dictionary, int steps, PrintWriter printLog) {
        this.dictionary = dictionary;
        this.steps = steps;
        this.printLog = printLog;
        helperDictionary = new ArrayList<>(dictionary.getWords());
    }

    public int getCurrentSteps() {
        return currentSteps;
    }

    public String getAnswer() {
        return answer;
    }

    public boolean startGame(String newAttempt) {

        if (newAttempt.isBlank()) {
            printLog.println("Пользователь запросил подсказку");
            helper();
            return false;
        } else {
            currentSteps++;
            printLog.println("Попытка № - " + currentSteps + " Пользователь ввел слово - " + newAttempt);
            String formatNewAttempt = formatString(newAttempt);
            printLog.println("Привели строку к общему виду - " + formatNewAttempt);// Приводим строку к общему виду
            return checkWord(formatNewAttempt); // Проверяем полученную строку
        }

    }

    public void choiseAnswer() { // Выбор/загадывание слова
        int index = new Random().nextInt(dictionary.getWords().size());
        answer = dictionary.getWords().get(index);
    }

    private boolean checkWord(String word) {
        boolean isStringValid = checkWordForFormat(word); // Валидация строки введеннго пользователем
        boolean isWordContainsInDictionary = dictionary.contains(word);
        try {
            if (!isWordContainsInDictionary) throw new WordNotFoundInDictionary("Введенное слово не найдено в словаре");
        } catch (WordNotFoundInDictionary e) {
            printLog.println(e.getMessage());
            System.out.println(e.getMessage());
        }

        if (isStringValid && isWordContainsInDictionary) {
            return analisUsersAttempt(word); // Если строка валидная, и он есть в словаре, передаем дальше на сравнение
        } else {
            currentSteps--;
            return false;
        }
    }

    private boolean checkWordForFormat(String word) {
        boolean isCorrectFormatWord = word.trim().toLowerCase().matches("[а-я]{5}");
        try {
            if (!isCorrectFormatWord) throw new IncorrectFormatWord("Введено не корректное слово");
        } catch (IncorrectFormatWord e) {
            printLog.println(e.getMessage());
            System.out.println(e.getMessage());
        }
        return isCorrectFormatWord;
    }

    private boolean analisUsersAttempt(String word) {  // Отображение подсказки с символами
        String stringHelp = "";
        if (word.equals(answer)) {
            printLog.println("Пользователь угадал слово");
            System.out.println("Поздравляем! Вы угадали слово!");
            return true;
        } else {
            helperDictionary.remove(word);
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == answer.charAt(i)) {
                    stringHelp += '+';
                    rightlyCharMap.put(word.charAt(i), i);
                    existingChar.add(word.charAt(i));
                } else if (answer.indexOf(word.charAt(i)) != -1) {
                    stringHelp += '^';
                    existingChar.add(word.charAt(i));
                } else {
                    stringHelp += '-';
                    notExistingChar.add(word.charAt(i));
                }
            }
            usersAttemptList.add(word);
            printLog.println("Подсказка для пользователя по результату ввода - " + stringHelp);
            System.out.println(stringHelp);
        }
        return false;
    }

    private String formatString(String st) {
        return st.toLowerCase().replace('ё', 'е').trim();
    }

    private void helper() {
        for (int i = 0; i < helperDictionary.size(); ) {
            String word = helperDictionary.get(i);
            if (!checkNotIncloudNotExistingChar(word) || !checkIncloudExistingChar(word)
                    || !charIndexMatching(word)) {
                helperDictionary.remove(i);
            } else i++;
        }
        String helpString = helperDictionary.get(new Random().nextInt(helperDictionary.size()));
        printLog.println("Подсказка - " + helpString);
        System.out.println(helpString);

    }

    private boolean checkNotIncloudNotExistingChar(String str) { // Проверяем наличие символов, которых в загаданном слове не должно быть
        for (char ch : notExistingChar) {
            if (str.indexOf(ch) != -1) {
                return false;
            }
        }
        return true;
    }

    private boolean checkIncloudExistingChar(String str) { // Проверяем наличие символов, которых в загаданном слове не должно быть
        for (char ch : existingChar) {
            if (str.indexOf(ch) == -1) {
                return false;
            }
        }
        return true;
    }

    private boolean charIndexMatching(String str) { // Проверяем наличие символов, которых в загаданном слове не должно быть
        for (char ch : rightlyCharMap.keySet()) {
            if (str.charAt(rightlyCharMap.get(ch)) != ch) {
                return false;
            }
        }
        return true;
    }

    public int getSteps() {
        return steps;
    }
}
