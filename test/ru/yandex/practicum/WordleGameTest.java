package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.data.GameSettings;
import java.io.PrintWriter;

import static org.junit.jupiter.api.Assertions.*;

public class WordleGameTest {
    private WordleDictionary wordleDictionary;
    private WordleGame wordleGame;
    PrintWriter printWriter;

    @BeforeEach
    public void beforeEach() {
        wordleDictionary = new WordleDictionary();
        wordleDictionary.add("книга");
        printWriter = new PrintWriter(System.out, true);
        wordleGame = new WordleGame(wordleDictionary, GameSettings.GAMES_STEPS, printWriter);
    }

    @Test
    public void getStepsAfterStartsGameTest() {
        assertEquals(GameSettings.GAMES_STEPS, wordleGame.getSteps());
    }

    @Test
    public void getCurrentStepsAfterStartsGameTest() {
        assertEquals(0, wordleGame.getCurrentSteps());
    }

    @Test
    public void getCurrentStepsAfterOneStepsCorrectlyAttemptTest() {
        wordleGame.choiseAnswer();
        wordleDictionary.add("авеню");
        wordleGame.startGame("авеню");
        assertEquals(1, wordleGame.getCurrentSteps());
    }

    @Test
    public void getCurrentStepsAfterOneStepsAttemptNotIncloudDictionaryTest() {
        wordleDictionary.add("ааааа");
        wordleGame.startGame("авеню");
        assertEquals(0, wordleGame.getCurrentSteps());
    }

    @Test
    public void getCurrentStepsAfterOneStepsIncorrectAttemptTest() {
        wordleDictionary.add("а)))))");
        wordleGame.startGame("авеню");
        assertEquals(0, wordleGame.getCurrentSteps());
    }

    @Test
    public void getCurrentStepsAfterOverStepsTest() {
        wordleGame.choiseAnswer();
        wordleDictionary.add("авеню");
        for (int i=0; i<GameSettings.GAMES_STEPS; i++){
            wordleGame.startGame("авеню");
        }
        assertEquals(6, wordleGame.getCurrentSteps());
    }

    @Test
    public void choiseAnswerOneWordTest() {
        wordleDictionary.add("книга");
        wordleGame.choiseAnswer();
        assertEquals("книга", wordleGame.getAnswer());
    }

    @Test
    public void choiseAnswerFewWordsTest() {
        wordleDictionary.add("книга");
        wordleDictionary.add("авеню");
        wordleGame.choiseAnswer();
        assertTrue(wordleGame.getAnswer().equals("книга") ||  wordleGame.getAnswer().equals("авеню"));
    }

    @Test
    public void startGameUsersAttemptEqualsAnswerReturnTrueTest() {
        wordleGame.choiseAnswer();
        assertTrue(wordleGame.startGame("книга"));
    }

    @Test
    public void startGameUsersAttemptWithSpaceEqualsAnswerReturnTrueTest() {
        wordleGame.choiseAnswer();
        assertTrue(wordleGame.startGame("  книга  "));
    }

    @Test
    public void startGameUsersAttemptIsBlankReturnFalseTest() {
        wordleGame.choiseAnswer();
        assertFalse(wordleGame.startGame(" "));
    }

    @Test
    public void startGameUsersAttemptIsNotValidReturnFalseTest() {
        wordleGame.choiseAnswer();
        assertFalse(wordleGame.startGame("aaa"));
    }

    @Test
    public void startGameUsersAttemptNotEqualsAnswerReturnFalseTest() {
        wordleGame.choiseAnswer();
        wordleDictionary.add("квеню");
        assertFalse(wordleGame.startGame("квеню"));
    }
}
