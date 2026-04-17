package ru.yandex.practicum;

import ru.yandex.practicum.data.GameSettings;
import ru.yandex.practicum.exceptions.GameStepsOverException;

import java.io.*;
import java.util.Scanner;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) {
        // Подготовка для запуска игры

        Scanner scanner = new Scanner(System.in);
        Wordle wordle = new Wordle();
        try (FileOutputStream logFile = new FileOutputStream("logFile.txt");
             PrintWriter printLog = new PrintWriter(logFile)) {
            WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader("words_ru.txt");
            WordleGame wordleGame = new WordleGame(wordleDictionaryLoader.loadDictionary(), GameSettings.GAMES_STEPS, printLog);
            playWordleGame(wordle, wordleGame, scanner, printLog); // Запуск игры
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void playWordleGame(Wordle wordle, WordleGame wordleGame, Scanner scanner, PrintWriter printLog) {
        boolean isGuessed = false;
        wordleGame.choiseAnswer(); // Компьютер загадывает слово;
        printLog.println("Игра началась. Загадано слово - " + wordleGame.getAnswer());
        wordle.initGame();

        while (isGuessed == false && wordleGame.getCurrentSteps() < wordleGame.getSteps()) {
            wordle.printGameSteps(wordleGame);
            String newAttempt = scanner.nextLine();
            isGuessed = wordleGame.startGame(newAttempt);
        }
        try {
            if (!isGuessed) {
                throw new GameStepsOverException("Вы проиграли. У Вас закончились ходы");
            }
        } catch (GameStepsOverException e) {
            printLog.println("Пользователь проиграл. Закончились ходы");
            System.out.println(e.getMessage());
        }

    }

    private void initGame() { // Выбор/загадывание слова
        System.out.println("Компьютер загадал слово. Попробуйте его угадать за " + GameSettings.GAMES_STEPS + " шагов");
        System.out.println("Вводите в консоль слово длиною " + GameSettings.WORD_LENGTH + " символов на кирилице без использованя спецзнаков" +
                ", существительное в единственном числе в именительном падеже");
    }

    private void printGameSteps(WordleGame wordleGame) {
        System.out.println("Осталось попыток - " + (GameSettings.WORD_LENGTH - wordleGame.getCurrentSteps()));
        System.out.println("Введите слово либо нажмите enter для получения подсказок на основе прежних попыток: ");
    }

}
