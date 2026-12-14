package service;

import entity.Word;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class WordSortService {

    public List<Word> extractWords(String text) {

        List<Word> words = new ArrayList<>();

        String[] tokens = text.split("[^A-Za-zА-Яа-яЁё]+");

        for (String token : tokens) {
            if (!token.isEmpty()) {
                words.add(new Word(token));
            }
        }

        return words;
    }

    public List<Word> sortByLetterCount(String text, char letter) {

        List<Word> words = extractWords(text);

        words.sort(Comparator
                        .comparingInt(
                                (Word word)
                                        -> countLetter(
                                        word.getValue(),
                                        letter))
                        .thenComparing(
                                word ->
                                        word.getValue()
                                                .toLowerCase())
        );

        return words;
    }

    private int countLetter(String word, char letter) {

        return (int) word.toLowerCase().chars().filter(ch -> ch == Character.toLowerCase(letter)).count();
    }
}
