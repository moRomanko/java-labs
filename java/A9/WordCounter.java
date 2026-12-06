package A9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordCounter {

    private static final String REGEX_PUNCTUATION = "[^а-яА-Яa-zA-Z0-9\\s]";
    private static final String REGEX_SPACES = "\\s+";

    public Map<String, Integer> countWordsWithString(String text) {
        Map<String, Integer> result = new HashMap<>();

        if (text == null || text.isBlank()) {
            return result;
        }

        String normalizedText = text
                .toLowerCase()
                .replaceAll(REGEX_PUNCTUATION, "");

        String[] words = normalizedText.split(REGEX_SPACES);

        for (String word : words) {
            result.put(word, result.getOrDefault(word, 0) + 1);
        }

        return result;
    }

    public Map<String, Integer> countWordsWithStream(String text) {
        if (text == null || text.isBlank()) {
            return new HashMap<>();
        }

        String normalizedText = text
                .toLowerCase()
                .replaceAll(REGEX_PUNCTUATION, "");

        return Arrays.stream(normalizedText.split(REGEX_SPACES))
                .collect(Collectors.toMap(
                        Function.identity(),
                        word -> 1,
                        Integer::sum
                ));
    }
}