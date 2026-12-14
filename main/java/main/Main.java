// 9. Все слова текста рассортировать по возрастанию количества заданной буквы в слове.
// Слова с одинаковым количеством расположить в алфавитном порядке
package main;

import entity.*;
import reader.TextFileReader;
import service.WordSortService;
import writer.TextFileWriter;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            TextFileReader reader = new TextFileReader();

            WordSortService service = new WordSortService();

            TextFileWriter writer = new TextFileWriter();

            String text = reader.read("src\\main\\resources\\1.txt");

            char letter = 'а';

            List<Word> sortedWords = service.sortByLetterCount(text, letter);

            writer.write("src\\main\\data\\output.txt", sortedWords);

            System.out.println("Сортировка по наличию буквы '" + letter + "':");


            sortedWords.forEach(
                    word ->
                            System.out.println(
                                    word.getValue()));

        } catch (Exception e) {

            System.err.println(
                    "Error: "
                            + e.getMessage());

            e.printStackTrace();
        }
    }
}