package ru.yandex.practicum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WordleDictionaryTest {

    private WordleDictionary wordleDictionary;

    @BeforeEach
    public void beforeEach(){
        wordleDictionary = new WordleDictionary();

    }

    @Test
    public void wordleDictionaryCorrectWordWithLowerCaseAddWordInListTest(){
        wordleDictionary.add("книга");
        assertEquals("книга", wordleDictionary.getWords().get(0));
    }

    @Test
    public void wordleDictionaryCorrectWordWithUpperCaseAddWordInListWithLowerCaseTest(){
        wordleDictionary.add("Книга");
        assertEquals("книга", wordleDictionary.getWords().get(0));
    }

    @Test
    public void wordleDictionaryCorrectWordWithSpaceAddWordInListWithoutSpaceTest(){
        wordleDictionary.add(" Книга ");
        assertEquals("книга", wordleDictionary.getWords().get(0));
    }

    @Test
    public void wordleDictionaryLongWordDontAddInListTest(){
        wordleDictionary.add("книгаа");
        assertEquals(0, wordleDictionary.getWords().size());
    }

    @Test
    public void wordleDictionaryWordWithIncorrectCharAddReplaceWordInListTest(){
        wordleDictionary.add("ёжики");
        assertEquals("ежики", wordleDictionary.getWords().get(0));
    }

    @Test
    public void wordleDictionaryCurrentWordListContainsWordTest(){
        wordleDictionary.add("книга");
        assertTrue(wordleDictionary.contains("книга"));
    }

    @Test
    public void wordleDictionaryNotCurrentWordListDontContainsWordTest(){
        wordleDictionary.add("книга");
        assertFalse(wordleDictionary.contains("бугор"));
    }
}
